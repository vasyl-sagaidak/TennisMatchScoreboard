package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public final class ServletUtil {

    private ServletUtil(){}

    public static void routeResponse(int status, String acceptHeader, HttpServletRequest req,
                                     HttpServletResponse resp, String errMsg, String uri)
            throws ServletException, IOException {
        resp.setStatus(status);
        if (acceptHeader != null && acceptHeader.contains("application/json")) {
            resp.setContentType("application/json");
            resp.getWriter().write("{\"error\": \"" + errMsg + "\"}");
        } else {
            req.setAttribute("errorMessage", errMsg);
            req.getRequestDispatcher(uri).forward(req, resp);
        }


    }
}
