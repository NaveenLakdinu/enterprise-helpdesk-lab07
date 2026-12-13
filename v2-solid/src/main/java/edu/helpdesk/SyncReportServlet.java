package edu.helpdesk;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/sync-report")
public class SyncReportServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("text/plain;charset=UTF-8");
        long start = System.currentTimeMillis();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            res.sendError(HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                    "Synchronous report interrupted");
            return;
        }

        long elapsed = System.currentTimeMillis() - start;
        res.getWriter().println("Synchronous report finished");
        res.getWriter().println("Elapsed: " + elapsed + " ms");
        res.getWriter().println("Thread: " + Thread.currentThread().getName());
    }
}