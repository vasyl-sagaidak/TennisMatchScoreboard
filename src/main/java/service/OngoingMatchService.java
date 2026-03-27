package service;

import model.Match;
import model.MatchScore;
import model.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OngoingMatchService {

    private static final OngoingMatchService INSTANCE = new OngoingMatchService();

    final Map<UUID, Match> matches = new ConcurrentHashMap<>();
    final Map<UUID, MatchScore> matchScores = new ConcurrentHashMap<>();

    private OngoingMatchService(){}

    public static OngoingMatchService getInstance() {
        return INSTANCE;
    }

    public void createMatch(UUID matchId, Player player1, Player player2) {
        Match match = new Match();
        match.setPlayer1(player1);
        match.setPlayer2(player2);
        matches.put(matchId, match);

        MatchScore currentMatchScore = new MatchScore();
        currentMatchScore.setPlayer1(player1);
        currentMatchScore.setPlayer2(player2);
        matchScores.put(matchId, currentMatchScore);
    }

    public Match getMatch(UUID id) {
        return matches.get(id);
    }

    public void removeMatch(UUID id) {
        matches.remove(id);
    }

    public MatchScore getMatchScore(UUID id) {
        return matchScores.get(id);
    }

    public void removeMatchScore(UUID id) {
        matchScores.remove(id);
    }

}
