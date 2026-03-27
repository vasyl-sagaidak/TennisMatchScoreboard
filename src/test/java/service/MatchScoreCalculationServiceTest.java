package service;

import model.MatchScore;
import model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static util.Constants.*;

class MatchScoreCalculationServiceTest {

        private MatchScoreCalculationService service;
        private MatchScore score;
        private Player p1;
        private Player p2;

        @BeforeEach
    void setUp() {
            service = new MatchScoreCalculationService();
            p1 = new Player();
            p1.setPlayerName("Bob");
            p2 = new Player();
            p2.setPlayerName("Alice");

            score = new MatchScore();
            score.setPlayer1(p1);
            score.setPlayer2(p2);
        }

    @Test
    @DisplayName("Очки должны расти: 0 -> 15 -> 30 -> 40")
    void testRegularPointsSequenceAscCase() {
            service.playerWinsPoint(score, p1);
            assertEquals(FIFTEEN, score.getPlayer1Points());

            service.playerWinsPoint(score, p1);
            assertEquals(THIRTY, score.getPlayer1Points());

            service.playerWinsPoint(score, p1);
            assertEquals(FORTY, score.getPlayer1Points());
    }

    @Test
    @DisplayName("Игрок выигрывает гейм после счета 40-0")
    void testWinGameFromFortyZeroCase() {
            score.setPlayer1Points(FORTY);
            score.setPlayer2Points(ZERO);

            service.playerWinsPoint(score, p1);

            assertEquals(ONE, score.getPlayer1Games());
            assertEquals(ZERO, score.getPlayer2Games());
    }

    @Test
    @DisplayName("Ситуация (Ровно-Deuce) и (Больше-Advantage)")
    void testDeuceAndAdvantageCase() {
            score.setPlayer1Points(FORTY);
            score.setPlayer2Points(FORTY);

        // P1 получает Advantage
        service.playerWinsPoint(score, p1);
        assertTrue(score.isPlayer1Advantage());

        // P2 выигрывает очко -> снова Deuce
        service.playerWinsPoint(score, p2);
        assertFalse(score.isPlayer1Advantage());
        assertFalse(score.isPlayer2Advantage());
        assertEquals(FORTY, score.getPlayer1Points());

        // P1 снова Advantage, а затем выигрывает гейм
        service.playerWinsPoint(score, p1);
        service.playerWinsPoint(score, p1);

        assertEquals(ONE, score.getPlayer1Games());
        assertFalse(score.isPlayer1Advantage());
    }

    @Test
    @DisplayName("Переход в TieBreak при счете 6-6 по геймам")
    void testEnteringTieBreakCase() {
            score.setPlayer1Games(SIX);
            score.setPlayer2Games(FIVE);
            score.setPlayer2Points(FORTY);

            // P2 выигрывает гейм, становится 6-6
        service.playerWinsPoint(score, p2);

        assertEquals(SIX, score.getPlayer1Games());
        assertEquals(SIX, score.getPlayer2Games());
        assertTrue(score.isTieBreak());
    }

    @Test
    @DisplayName("Выигрыш TieBreak со счетом 7-5")
    void testWinTieBreakSevenOverFiveCase() {
            score.setTieBreak(true);
            score.setPlayer1Points(SIX);
            score.setPlayer2Points(FIVE);

            // P1 выигрывает очко, счет 7-5 в тай-брейке
        service.playerWinsPoint(score, p1);

        assertEquals(ONE, score.getPlayer1Sets());
        assertFalse(score.isTieBreak());
        assertEquals(ZERO, score.getPlayer1Games());
    }

    @Test
    @DisplayName("Матч заканчивается после победы в двух сетах")
    void testMatchFinishAfterTwoSetWinCase() {
            score.setPlayer1Sets(ONE);
            score.setPlayer1Games(FIVE);
            score.setPlayer1Points(FORTY);

            // Выигрываем второй сет
        service.playerWinsPoint(score, p1);

        assertTrue(service.isMatchFinished(score));
        assertEquals(p1, service.getMatchWinner(score));
    }
}