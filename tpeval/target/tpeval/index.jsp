<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>FitCampus - Accueil</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        nav a { margin-right: 15px; text-decoration: none; color: #0056b3; font-weight: bold; }
    </style>
</head>
<body>
    <h1>FitCampus - University Sports Centre</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/catalog">Class Catalog</a>
        <a href="${pageContext.request.contextPath}/cart">My Cart</a>
        <a href="${pageContext.request.contextPath}/checkout">Checkout</a>
        <a href="${pageContext.request.contextPath}/history">Booking History</a>
    </nav>
    <p>Welcome to FitCampus! Browse our gym classes and book your sessions online.</p>
</body>
</html>