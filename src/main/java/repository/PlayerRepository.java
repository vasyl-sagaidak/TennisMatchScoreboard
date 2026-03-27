package repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.Player;
import util.HibernateUtil;

import java.util.List;

public class PlayerRepository {

    public List<Player> findAll() {
        List<Player> playerList;
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            playerList = em
                    .createQuery("SELECT p FROM Player p", Player.class)
                    .getResultList();
        } finally {
            em.close();
        }
        return playerList;
    }

    public Player findById(Integer id) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            return em.find(Player.class, id);
        } finally {
            em.close();
        }
    }

    public Player findByName(String name) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Player> result;
        try {
            String jpql = """
                    SELECT p
                    FROM Player p
                    WHERE p.playerName = :name
                    """;
            result = em.createQuery(jpql, Player.class)
                    .setParameter("name", name)
                    .getResultList();
        } finally {
            em.close();
        }
        return result.isEmpty() ? null : result.get(0);
    }

    public void save(Player player) {
        HibernateUtil.executeInTransaction(em ->
                em.persist(player)
        );
//        EntityManager em = HibernateUtil.getEntityManager();
//        EntityTransaction transaction = em.getTransaction();
//        try {
//            transaction.begin();
//            em.persist(player);
//            transaction.commit();
//        } catch (Exception e) {
//            if (transaction.isActive()) {
//                transaction.rollback();
//            }
//            throw new RuntimeException(e);
//        } finally {
//            em.close();
//        }

    }

    public void update(Player player) {
        HibernateUtil.executeInTransaction(em ->
                em.merge(player)
        );
//        EntityManager em = HibernateUtil.getEntityManager();
//        EntityTransaction transaction = em.getTransaction();
//        try {
//            transaction.begin();
//            em.merge(player);
//            transaction.commit();
//        } catch (Exception e) {
//            if (transaction.isActive()) {
//                transaction.rollback();
//            }
//            throw new RuntimeException(e);
//        } finally {
//            em.close();
//        }
    }

    public void delete(Player player) {
        HibernateUtil.executeInTransaction(em ->
                em.remove(em.merge(player))
        );
//        EntityManager em = HibernateUtil.getEntityManager();
//        EntityTransaction transaction = em.getTransaction();
//        try {
//            transaction.begin();
//            em.remove(em.merge(player));
//            transaction.commit();
//        } catch (Exception e) {
//            if (transaction.isActive()) {
//                transaction.rollback();
//            }
//            throw new RuntimeException(e);
//        } finally {
//            em.close();
//        }
    }

}
