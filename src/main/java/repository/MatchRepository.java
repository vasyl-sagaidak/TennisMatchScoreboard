package repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.Match;
import util.HibernateUtil;

import java.util.List;

public class MatchRepository {

    public void save(Match match) {
//        HibernateUtil.executeInTransaction(em -> em.persist(match));
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(match);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Match> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Match> matchList;
        try {
            String jpql = """
                    SELECT m FROM Match m
                    JOIN FETCH m.player1
                    JOIN FETCH m.player2
                    """;
            matchList = em
                    .createQuery(jpql, Match.class)
                    .getResultList();
        } finally {
            em.close();
        }
        return matchList;
    }

    public List<Match> findByPlayerName(String name) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Match> byPlayerNameList;
        String joinSql =
                """
                SELECT m FROM Match m
                JOIN FETCH m.player1
                JOIN FETCH m.player2
                WHERE m.player1.playerName = :name
                OR m.player2.playerName = :name
                ORDER BY m.matchId DESC
                """;
        try {
            byPlayerNameList = em
                    .createQuery(joinSql, Match.class)
                    .setParameter("name", name)
                    .getResultList();
        } finally {
            em.close();
        }
        return byPlayerNameList;
    }

    public List<Match> findPaginated(int page, int size) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            String jpql = """
                    SELECT m FROM Match m
                    JOIN FETCH m.player1
                    JOIN FETCH m.player2
                    ORDER BY m.matchId DESC
                    """;
            return em.createQuery(jpql, Match.class)
                    .setFirstResult((page - 1) * size) // смещение
                    .setMaxResults(size)               // сколько взять
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
