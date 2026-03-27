package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Match;
import service.FinishedMatchesPersistenceService;

import java.io.IOException;
import java.util.List;

import static util.Constants.*;

@WebServlet("/matches")
public class MatchesServlet extends HttpServlet {
    private final FinishedMatchesPersistenceService service =
            new FinishedMatchesPersistenceService();

    private final int page_size = FIVE;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pageParam = req.getParameter("page");
        String filter = req.getParameter("filter_by_player_name");

        int page = ONE;

        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException ignored) {}
        }

        List<Match> matches = service.getMatches(page, page_size, filter);

        req.setAttribute("matches", matches);
        req.setAttribute("currentPage", page);
        req.setAttribute("filter", filter);

        req.getRequestDispatcher("/WEB-INF/matches.jsp")
                .forward(req, resp);
    }
}
