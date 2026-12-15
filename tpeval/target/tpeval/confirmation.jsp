<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - Booking Confirmation</title>
</head>

<body>

    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/catalog">Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/history">History</a>
    </nav>

    <h1>Booking Confirmation</h1>

    <p>Your bookings have been successfully confirmed!</p>

    <table border="1">
        <thead>
            <tr>
                <th>Booking ID</th>
                <th>Class Name</th>
                <th>Price</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="booking" items="${requestScope.bookings}">
                <tr>
                    <td>${booking.id}</td>
                    <td><c:out value="${booking.className}"/></td>
                    <td>€${booking.price}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <p>
        <strong>Total Price: €${requestScope.totalPrice}</strong>
    </p>

    <a href="${pageContext.request.contextPath}/catalog">
        Back to Catalog
    </a>

</body>
</html>