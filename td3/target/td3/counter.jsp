<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
  <head>
    <title>Counter</title>
    <meta charset="UTF-8" />
  </head>
  <body>
    <h1>Counter</h1>
    <p> pour <%= session.getAttribute("prenom") %></p>
    <p>Le compteur est à : <%= session.getAttribute("counter") %></p>
  </body>
</html>
