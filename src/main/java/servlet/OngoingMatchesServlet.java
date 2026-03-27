package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Match;
import model.MatchScore;
import model.Player;
import repository.MatchRepository;
import service.FinishedMatchesPersistenceService;
import service.MatchScoreCalculationService;
import service.OngoingMatchService;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/match-score")
public class OngoingMatchesServlet extends HttpServlet {
    private final OngoingMatchService ongoingMatchService = OngoingMatchService.getInstance();
    private final MatchScoreCalculationService calculationService = new MatchScoreCalculationService();
    private final MatchRepository matchRepository = new MatchRepository();
    private final FinishedMatchesPersistenceService fmps = new FinishedMatchesPersistenceService();

    // GET - показать счет
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        UUID matchId = UUID.fromString(req.getParameter("uuid"));

        Match match = ongoingMatchService.getMatch(matchId);
        MatchScore score = ongoingMatchService.getMatchScore(matchId);


        if (match == null || score == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Match not found");
            return;
        }

        req.setAttribute("match", match);
        req.setAttribute("score", score);

        req.getRequestDispatcher("/WEB-INF/match-score.jsp")
                .forward(req, resp);

    }

    // POST - Обработка очка
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID matchId = UUID.fromString(req.getParameter("uuid"));
        String winnerParam = req.getParameter("winner");

        Match match = ongoingMatchService.getMatch(matchId);
        MatchScore matchScore = ongoingMatchService.getMatchScore(matchId);

        if (match == null || matchScore == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Player winner;

        if ("player1".equals(winnerParam)) {
            winner = match.getPlayer1();
        } else if("player2".equals(winnerParam)) {
            winner = match.getPlayer2();
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid winner");
            return;
        }

        // обновляем счет
        calculationService.playerWinsPoint(matchScore, winner);

        // проверяем конец матча
        if (calculationService.isMatchFinished(matchScore)) {

            ongoingMatchService.removeMatch(matchId);
            ongoingMatchService.removeMatchScore(matchId);

            // сохранить в БД
            Player matchWinner = calculationService.getMatchWinner(matchScore);
            match.setWinner(matchWinner);

            matchRepository.save(match);

            req.setAttribute("match", match);
            req.setAttribute("score", matchScore);

            req.getRequestDispatcher("/WEB-INF/match-result.jsp")
                    .forward(req, resp);
            return;
        }

        // если матч продолжается
        resp.sendRedirect(req.getContextPath() + "/match-score?uuid=" + matchId);
    }
}
