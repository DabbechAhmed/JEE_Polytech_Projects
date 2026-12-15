<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Notes des étudiants</title>
</head>
<body>
    <h1>Notes des étudiants</h1>

    <c:if test="${empty requestScope.RESULTS_LIST}">
        <p>Aucune note n'a été saisie.</p>
    </c:if>

    <table>
        <thead>
            <tr>
                <th>Prénom</th>
                <th>Nom</th>
                <th>Note</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${requestScope.RESULTS_LIST}" var="result">
                <tr>
                    <td><c:out value="${result.studentBean.firstName}" /></td>
                    <td><c:out value="${result.studentBean.name}" /></td>
                    <td><c:out value="${result.noteBean.note}" /></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${not empty requestScope.RESULTS_MEAN}">
        <p>Moyenne : <c:out value="${requestScope.RESULTS_MEAN}" /></p>
    </c:if>
</body>
</html>