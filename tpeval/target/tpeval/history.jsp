<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - Booking History</title>
</head>

<body>

    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/catalog">Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/history">History</a>
    </nav>

    <h1>Booking History</h1>

    <form action="${pageContext.request.contextPath}/history"
          method="get">

        <label for="email">Email:</label>

        <input type="email"
               id="email"
               name="email"
               value="<c:out value='${requestScope.email}'/>"
               required>

        <button type="submit">Search</button>

    </form>

    <c:if test="${not empty requestScope.email}">

        <c:choose>

            <c:when test="${empty requestScope.bookings}">
                <p>No booking found.</p>
            </c:when>

            <c:otherwise>

                <h2>Booking Results</h2>

                <table border="1">
                    <thead>
                        <tr>
                            <th>Booking ID</th>
                            <th>Member Name</th>
                            <th>Class Name</th>
                            <th>Price</th>
                            <th>Booking Date</th>
                        </tr>
                    </thead>

                    <tbody>
                        <c:forEach var="booking"
                                   items="${requestScope.bookings}">

                            <tr>
                                <td>${booking.id}</td>
                                <td><c:out value="${booking.memberName}"/></td>
                                <td><c:out value="${booking.className}"/></td>
                                <td>€${booking.price}</td>
                                <td>${booking.bookingDate}</td>
                            </tr>

                        </c:forEach>
                    </tbody>
                </table>

                <p>
                    <strong>
                        Total Amount Spent: €${requestScope.totalPrice}
                    </strong>
                </p>

            </c:otherwise>

        </c:choose>

    </c:if>

</body>
</html>