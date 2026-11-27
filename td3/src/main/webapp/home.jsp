<%@page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<html>
  <head>
    <title>Ma page d'accueil</title>
    <meta charset="UTF-8" />
  </head>
  <body>
    <h1>Ma page d'accueil</h1>
    <% String prenom = (String) session.getAttribute("prenom"); %>
    <h1>
      Salut <%= prenom %> ! Bienvenue sur ma page d'accueil.
    </h1>
  </body>
</html>
