<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - My Cart</title>
</head>

<body>

    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/catalog">Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/history">History</a>
    </nav>

    <h1>My Booked Classes (Cart)</h1>

    <c:choose>

        <c:when test="${empty sessionScope.cart.classes}">

            <p>Your cart is empty.</p>

            <p>
                <a href="${pageContext.request.contextPath}/catalog">
                    Browse the catalog
                </a>
                to book a class.
            </p>

        </c:when>

        <c:otherwise>

            <table border="1">
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Coach</th>
                        <th>Schedule</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="gc"
                               items="${sessionScope.cart.classes}">

                        <tr>
                            <td>${gc.name}</td>
                            <td>${gc.coach}</td>
                            <td>${gc.schedule}</td>
                            <td>${gc.category}</td>
                            <td>€${gc.price}</td>

                            <td>
                                <form
                                    action="${pageContext.request.contextPath}/cancel"
                                    method="post">

                                    <input type="hidden"
                                           name="classId"
                                           value="${gc.id}">

                                    <button type="submit">
                                        Cancel
                                    </button>

                                </form>
                            </td>
                        </tr>

                    </c:forEach>
                </tbody>
            </table>

            <p>
                <strong>
                    Total Price: €${sessionScope.cart.totalPrice}
                </strong>
            </p>

            <a href="${pageContext.request.contextPath}/checkout">
                Proceed to Checkout
            </a>

        </c:otherwise>

    </c:choose>

</body>
</html>