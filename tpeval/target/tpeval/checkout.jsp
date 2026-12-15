<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - Checkout</title>
</head>

<body>

    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/catalog">Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/history">History</a>
    </nav>

    <h1>Checkout</h1>

    <c:choose>

        <c:when test="${not empty errorMessage}">

            <p>${errorMessage}</p>

            <a href="${pageContext.request.contextPath}/cart">
                Back to My Cart
            </a>

        </c:when>

        <c:otherwise>

            <h2>Booking Summary</h2>

            <table border="1">
                <thead>
                    <tr>
                        <th>Class Name</th>
                        <th>Category</th>
                        <th>Price</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="gc" items="${classes}">
                        <tr>
                            <td>${gc.name}</td>
                            <td>${gc.category}</td>
                            <td>€${gc.price}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>

            <p>
                <strong>Total Price: €${totalPrice}</strong>
            </p>

            <h2>Member Information</h2>

            <form action="${pageContext.request.contextPath}/checkout"
                  method="post">

                <p>
                    <label for="memberName">Name:</label>

                    <input type="text"
                           id="memberName"
                           name="memberName"
                           required>
                </p>

                <p>
                    <label for="memberEmail">Email:</label>

                    <input type="email"
                           id="memberEmail"
                           name="memberEmail"
                           required>
                </p>

                <button type="submit">Confirm booking</button>

            </form>

        </c:otherwise>

    </c:choose>

</body>
</html>