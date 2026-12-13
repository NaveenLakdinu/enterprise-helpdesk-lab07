<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Enterprise Helpdesk - Submitted Requests</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 2rem; background: #f5f7fa; color: #1f2933; }
        main { max-width: 720px; margin: 0 auto; background: #ffffff; padding: 2rem; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }
        nav { margin-bottom: 1.5rem; }
        nav a { margin-right: 1rem; color: #0f4c81; text-decoration: none; font-weight: bold; }
        table { width: 100%; border-collapse: collapse; margin-top: 1rem; }
        th, td { border: 1px solid #cbd2d9; padding: 0.6rem; text-align: left; }
        th { background: #e6eef8; }
        footer { margin-top: 2rem; font-size: 0.9rem; color: #52606d; }
    </style>
</head>
<body>
<main>
    <%@ include file="fragments/header.jspf" %>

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
                    <c:forEach var="row" items="${requests}">
                        <tr>
                            <td><c:out value="${row.id}" /></td>
                            <td><c:out value="${row.name}" /></td>
                            <td><c:out value="${row.type}" /></td>
                            <td><c:out value="${row.priority}" /></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <jsp:include page="/WEB-INF/views/fragments/footer.jsp" />
</main>
</body>
</html>