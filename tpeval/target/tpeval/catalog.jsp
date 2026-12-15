<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - Class Catalog</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        nav { margin-bottom: 20px; }
        nav a { margin-right: 15px; text-decoration: none; color: #0056b3; font-weight: bold; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #f4f4f4; }
        .error { color: red; font-weight: bold; margin-bottom: 15px; }
        .full { color: #888; font-weight: bold; }
    </style>
</head>
<body>
    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/catalog">Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/history">History</a>
    </nav>

    <h1>Gym Class Catalog</h1>

    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <table>
        <thead>
            <tr>
                <th>Name</th>
                <th>Coach</th>
                <th>Schedule</th>
                <th>Category</th>
                <th>Price</th>
                <th>Available Spots</th>
                <th>Description</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="gc" items="${classes}">
                <tr>
                    <td>${gc.name}</td>
                    <td>${gc.coach}</td>
                    <td>${gc.schedule}</td>
                    <td>${gc.category}</td>
                    <td>€${gc.price}</td>
                    <td>${gc.availableSpots}</td>
                    <td>${gc.description}</td>
                    <td>
                        <c:choose>
                            <c:when test="${gc.availableSpots > 0}">
                                <form action="${pageContext.request.contextPath}/book" method="post" style="margin:0;">
                                    <input type="hidden" name="classId" value="${gc.id}" />
                                    <button type="submit">Book</button>
                                </form>
                            </c:when>
                            <c:otherwise>
                                <span class="full">Full</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>