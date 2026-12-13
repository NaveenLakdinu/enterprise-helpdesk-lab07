<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enterprise Helpdesk - Confirmation</title>
    <style>
        body {
            font: 18px system-ui;
            max-width: 850px;
            margin: 3rem auto;
            background: #eef3f8;
            color: #142B49;
        }
        main { background: white; padding: 2rem; }
        a { color: #C92D35; }
    </style>
</head>
<body>
<main>
    <h1>Enterprise Helpdesk</h1>
    <p>Local educational demo. Data is lost on restart.
       Notifications are SIMULATED.</p>
    <nav>
        <a href="${pageContext.request.contextPath}/request">New request</a> |
        <a href="${pageContext.request.contextPath}/requests">Submitted requests</a>
    </nav>
    <h2>Request received</h2>
    <p>ID: ${requestIdHtml}</p>
    <p>Student: ${studentNameHtml}</p>
    <p>Type: ${requestTypeHtml}</p>
    <p>Priority: ${priorityHtml}</p>
    <p>Notification: ${channelHtml} - SIMULATED; no real message sent</p>
</main>
</body>
</html>
