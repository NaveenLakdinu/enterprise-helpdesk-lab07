package edu.helpdesk;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class RequestServlet extends HttpServlet {
  private RequestService service;
  private final HtmlRenderer renderer = new HtmlRenderer();

  @Override
  public void init() {
    service = ApplicationFactory.create();
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse res)
      throws ServletException, IOException {
    if (req.getServletPath().equals("/requests")) {
      java.util.List<java.util.Map<String, String>> viewRows =
          service.list().stream()
              .map(
                  item ->
                      java.util.Map.of(
                          "id", item.id(),
                          "name", item.name(),
                          "type", item.type(),
                          "priority", item.priority()))
              .toList();

      req.setAttribute("requests", viewRows);
      req.getRequestDispatcher("/WEB-INF/views/requests.jsp").forward(req, res);
      return;
    }

    renderer.form(res);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse res)
      throws ServletException, IOException {
    if (!req.getServletPath().equals("/request")) {
      res.setStatus(405);
      res.setHeader("Allow", "GET");
      renderer.page(res, "<h2>Method not allowed</h2>");
      return;
    }
    req.setCharacterEncoding("UTF-8");
    HelpdeskRequest request;
    try {
      request =
          service.submit(
              req.getParameter("name"),
              req.getParameter("type"),
              req.getParameter("description"),
              req.getParameter("channel"));
    } catch (IllegalArgumentException error) {
      res.setStatus(400);
      renderer.page(
          res, "<h2>Invalid request</h2><p>" + HtmlRenderer.escape(error.getMessage()) + "</p>");
      return;
    }

    req.setAttribute("requestIdHtml", HtmlRenderer.escape(request.id()));
    req.setAttribute("studentNameHtml", HtmlRenderer.escape(request.name()));
    req.setAttribute("requestTypeHtml", HtmlRenderer.escape(request.type()));
    req.setAttribute("priorityHtml", HtmlRenderer.escape(request.priority()));
    req.setAttribute("channelHtml", HtmlRenderer.escape(request.channel()));

    req.getRequestDispatcher("/WEB-INF/views/confirmation.jsp").forward(req, res);
  }
}