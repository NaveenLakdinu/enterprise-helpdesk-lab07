<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enterprise Helpdesk - Requests</title>
    <style>
        body {
            font: 18px system-ui;
            max-width: 850px;
            margin: 3rem auto;
            background: #eef3f8;
            color: #142B49;
        }
        main { background: #FFFFFF; padding: 2rem; }
        a { color: #C92D35; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border-bottom: 1px solid #cad4df; padding: .6rem; text-align: left; }
        th { background: #e5edf5; }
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

    <h2>Submitted requests</h2>

    <c:choose>
        <c:when test="${empty requests}">
            <p>No requests yet.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Type</th>
                    <th>Priority</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${requests}">
                    <tr>
                        <td><c:out value="${item.id}" /></td>
                        <td><c:out value="${item.name}" /></td>
                        <td><c:out value="${item.type}" /></td>
                        <td><c:out value="${item.priority}" /></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</main>
</body>
</html>