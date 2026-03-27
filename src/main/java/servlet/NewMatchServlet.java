package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Match;
import model.Player;
import repository.MatchRepository;
import repository.PlayerRepository;
import service.OngoingMatchService;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/new-match")
public class NewMatchServlet extends HttpServlet {
    private final PlayerRepository playerRepository = new PlayerRepository();
    private final OngoingMatchService ongoingMatchService = OngoingMatchService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/new-match.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String player1Name = req.getParameter("player1Name");
        String player2Name = req.getParameter("player2Name");

        // Проверяем, кто пришел: Postman/JS-клиент или обычный браузер
        String acceptHeader = req.getHeader("Accept");

        // 1. Валидация
        if (player1Name == null || player1Name.isBlank()
                || player2Name == null || player2Name.isBlank()) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            if (acceptHeader != null && acceptHeader.contains("application/json")) {
                // Если это Postman/API: возвращаем JSON
                resp.setContentType("application/json");
                resp.getWriter().write("{\"error\": \"Names required.\"}");
        } else {
                // Если это браузер: возвращаем ту же страницу с сообщением
                req.setAttribute("errorMessage", "Нужно назвать игроков.");
                req.getRequestDispatcher("/WEB-INF/new-match.jsp").forward(req, resp);
            }
            return;
        }

        if (player1Name.equals(player2Name)) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            if (acceptHeader != null && acceptHeader.contains("application/json")) {
                resp.setContentType("application/json");
                resp.getWriter().write("{\"error\": \"Players must be different\"}");
            } else {
                // Если это браузер: возвращаем ту же страницу с сообщением
                req.setAttribute("errorMessage", "Игроки должны быть разными.");
                req.getRequestDispatcher("/WEB-INF/new-match.jsp").forward(req, resp);
            }
            return;
        }

        // 2. Найти или создать игроков
        Player player1 = findOrCreatePlayer(player1Name);
        Player player2 = findOrCreatePlayer(player2Name);

        // 3. Создать матч (пока без счета)
        UUID matchId = UUID.randomUUID();

        ongoingMatchService.createMatch(matchId, player1, player2);

        // 4. Редирект на страницу счета
        resp.sendRedirect(req.getContextPath() + "/match-score?uuid=" + matchId);
    }

    private Player findOrCreatePlayer(String name) {
        Player player = playerRepository.findByName(name);

        if (player == null) {
            player = new Player();
            player.setPlayerName(name);
            playerRepository.save(player);
        }
        return player;
    }

}
