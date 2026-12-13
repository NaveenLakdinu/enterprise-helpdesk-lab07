package edu.helpdesk;

import jakarta.servlet.AsyncContext;
import jakarta.servlet.AsyncEvent;
import jakarta.servlet.AsyncListener;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

@WebServlet(urlPatterns = "/async-report", asyncSupported = true)
public class AsyncReportServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/plain;charset=UTF-8");
        int delayMs = readInt(req.getParameter("delay"), 2000);
        int timeoutMs = readInt(req.getParameter("timeout"), 5000);
        boolean fail = "true".equalsIgnoreCase(req.getParameter("fail"));

        if (delayMs < 0 || delayMs > 10000 || timeoutMs < 100 || timeoutMs > 15000) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Use delay=0..10000 and timeout=100..15000 (milliseconds)");
            return;
        }

        AsyncContext async = req.startAsync();
        async.setTimeout(timeoutMs);
        AtomicBoolean finished = new AtomicBoolean(false);
        long start = System.currentTimeMillis();

        async.addListener(new AsyncListener() {
            @Override
            public void onTimeout(AsyncEvent event) throws IOException {
                finishOnce(async, finished,
                        HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                        "Async report timed out");
            }

            @Override
            public void onError(AsyncEvent event) throws IOException {
                finishOnce(async, finished,
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Async report failed in container");
            }

            @Override
            public void onComplete(AsyncEvent event) {
                System.out.println("Async request completed");
            }

            @Override
            public void onStartAsync(AsyncEvent event) { }
        });

        async.start(() -> {
            try {
                Thread.sleep(delayMs);
                if (fail) {
                    throw new IllegalStateException("Simulated report failure");
                }
                long elapsed = System.currentTimeMillis() - start;
                finishOnce(async, finished, HttpServletResponse.SC_OK,
                        "Asynchronous report finished\nElapsed: " + elapsed
                        + " ms\nWorker thread: " + Thread.currentThread().getName());
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                finishOnce(async, finished,
                        HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                        "Async report worker interrupted");
            } catch (Exception ex) {
                finishOnce(async, finished,
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Async report failed: " + ex.getMessage());
            }
        });
    }

    private static int readInt(String value, int defaultValue) {
        if (value == null) return defaultValue;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private static void finishOnce(AsyncContext async, AtomicBoolean finished,
                                   int status, String message) {
        if (!finished.compareAndSet(false, true)) return;

        try {
            HttpServletResponse response =
                    (HttpServletResponse) async.getResponse();
            if (!response.isCommitted()) response.setStatus(status);
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println(message);
        } catch (IOException | IllegalStateException ex) {
            System.err.println("Could not write async response: " + ex);
        } finally {
            try {
                async.complete();
            } catch (IllegalStateException ignored) {
            }
        }
    }
}