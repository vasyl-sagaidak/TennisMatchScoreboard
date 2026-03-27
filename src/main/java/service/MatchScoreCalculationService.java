package service;

import model.MatchScore;
import model.Player;

import static util.Constants.*;

public class MatchScoreCalculationService {

    public void playerWinsPoint(MatchScore match, Player winner) {

        if (match.isTieBreak()) {
            handleTieBreak(match, winner);
            return;
            }

        handleRegularGame(match, winner);
    }

    private void handleRegularGame(MatchScore match, Player winner) {
        Player one = match.getPlayer1();
        Player two = match.getPlayer2();

        if (isDeuce(match)) {
            handleDeuce(match, winner);
            return;
        }

        if (isGameWin(match, winner)) {
            winGame(match, winner);
            return;
        }

        addRegularPoint(match, winner);
    }

    private int nextPoint(int p) {
        return switch (p) {
            case ZERO -> FIFTEEN;
            case FIFTEEN -> THIRTY;
            case THIRTY -> FORTY;
            default -> p;
        };
    }

    private void addRegularPoint(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Points(nextPoint(match.getPlayer1Points()));
        } else {
            match.setPlayer2Points(nextPoint(match.getPlayer2Points()));
        }
    }

    private boolean isDeuce(MatchScore match) {
        return match.getPlayer1Points() == FORTY && match.getPlayer2Points() == FORTY;
    }

    private void handleDeuce(MatchScore match, Player winner) {
        if (match.isPlayer1Advantage() || match.isPlayer2Advantage()) {
            if (winner.equals(match.getPlayer1())) {
                if (match.isPlayer1Advantage()) {
                    winGame(match, winner);
                } else {
                    resetAdvantage(match);
                }
            } else {
                if (match.isPlayer2Advantage()) {
                    winGame(match, winner);
                } else {
                    resetAdvantage(match);
                }
            }
        } else {
            giveAdvantage(match, winner);
        }
    }

    private void giveAdvantage(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Advantage(true);
        } else {
            match.setPlayer2Advantage(true);
        }
    }

    private void resetAdvantage(MatchScore match) {
        match.setPlayer1Advantage(false);
        match.setPlayer2Advantage(false);
    }

    private boolean isGameWin(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            return match.getPlayer1Points() == FORTY && match.getPlayer2Points() < FORTY;
        } else {
            return match.getPlayer2Points() == FORTY && match.getPlayer1Points() < FORTY;
        }
    }

    private void winGame(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Games(match.getPlayer1Games() + ONE);
        } else {
            match.setPlayer2Games(match.getPlayer2Games() + ONE);
        }

        resetPoints(match);

        checkSetWin(match);
    }

    public void resetPoints(MatchScore match) {
        match.setPlayer1Points(ZERO);
        match.setPlayer2Points(ZERO);
        resetAdvantage(match);
    }

    private void checkSetWin(MatchScore match) {
        int oneGames = match.getPlayer1Games();
        int twoGames = match.getPlayer2Games();

        if (oneGames == SIX && twoGames == SIX) {
            match.setTieBreak(true);
            return;
        }

        if (oneGames >= SIX && oneGames - twoGames >= TWO) {
            winSet(match, match.getPlayer1());
        }

        if (twoGames >= SIX && twoGames - oneGames >= TWO) {
            winSet(match, match.getPlayer2());
        }
    }

    private void winSet(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Sets(match.getPlayer1Sets() + ONE);
        } else {
            match.setPlayer2Sets(match.getPlayer2Sets() + ONE);
        }

        resetGames(match);
    }

    private void handleTieBreak(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Points(match.getPlayer1Points() + ONE);
        } else {
            match.setPlayer2Points(match.getPlayer2Points() + ONE);
        }

        checkTieBreakWin(match);
    }

    private void checkTieBreakWin(MatchScore match) {
        int onePoints = match.getPlayer1Points();
        int twoPoints = match.getPlayer2Points();

        if (onePoints >= SEVEN && onePoints - twoPoints >= TWO) {
            winTieBreak(match, match.getPlayer1());
        }

        if (twoPoints >= SEVEN && twoPoints - onePoints >= TWO) {
            winTieBreak(match, match.getPlayer2());
        }
    }

    private void winTieBreak(MatchScore match, Player winner) {
        if (winner.equals(match.getPlayer1())) {
            match.setPlayer1Sets(match.getPlayer1Sets() + ONE);
        } else {
            match.setPlayer2Sets(match.getPlayer2Sets() + ONE);
        }

        match.setTieBreak(false);

        resetPoints(match);
        resetGames(match);
    }

    private void resetGames(MatchScore match) {
        match.setPlayer1Games(ZERO);
        match.setPlayer2Games(ZERO);
    }

    public boolean isMatchFinished(MatchScore match) {
        return match.getPlayer1Sets() == TWO || match.getPlayer2Sets() == TWO;
    }

    public Player getMatchWinner(MatchScore match) {
        if (!isMatchFinished(match)) {
            throw new IllegalStateException("Match is not finished yet");
        }

        if (match.getPlayer1Sets() == TWO) {
            return match.getPlayer1();
        } else {
            return match.getPlayer2();
        }
    }

}
