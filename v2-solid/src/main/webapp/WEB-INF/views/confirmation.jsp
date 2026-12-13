<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enterprise Helpdesk - Confirmation</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 2rem; background: #f5f7fa; color: #1f2933; }
        main { max-width: 720px; margin: 0 auto; background: #ffffff; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }
        nav { margin-bottom: 1.5rem; }
        nav a { margin-right: 1rem; color: #0f4c81; text-decoration: none; font-weight: bold; }
        footer { margin-top: 2rem; font-size: 0.9rem; color: #52606d; }
    </style>
</head>
<body>
<main>
    <%@ include file="fragments/header.jspf" %>

    <h2>Request received</h2>
    <p>ID: ${requestIdHtml}</p>
    <p>Student: ${studentNameHtml}</p>
    <p>Type: ${requestTypeHtml}</p>
    <p>Priority: ${priorityHtml}</p>
    <p>Notification: ${channelHtml} - SIMULATED; no real message sent</p>

    <jsp:include page="/WEB-INF/views/fragments/footer.jsp" />
</main>
</body>
</html>