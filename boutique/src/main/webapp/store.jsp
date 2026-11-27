<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
  <head>
    <meta charset="UTF-8" />
    <title>Boutique en ligne</title>
  </head>
  <body>
    <h1>Sélection des produits</h1>
    <form action="store" method="post">
      <fieldset>
        <legend>Liste des produits</legend>
        <table>
          <tr>
            <td>Stylo</td>
            <td><input type="number" name="penNb" value="${requestScope.USER_CART.penNumber}" /></td>
            <td></td>
          </tr>
          <tr>
            <td>Feutre</td>
            <td><input type="number" name="feltNb" value="${requestScope.USER_CART.feltNumber}" /></td>
            <td></td>
          </tr>
          <tr>
            <td>Gomme</td>
            <td><input type="number" name="rubberNb" value="${requestScope.USER_CART.rubberNumber}" /></td>
            <td></td>
          </tr>
        </table>
      </fieldset>
      <input type="submit" value="Valider" />
    </form>

    <fieldset>
      <legend>Récapitulatif du panier</legend>
      <table>
        <tr>
          <td>Panier :</td>
          <td>${requestScope.USER_CART.cartPrice}</td>
        </tr>
        <tr>
          <td>Frais livraison :</td>
          <td>${requestScope.USER_CART.shippingCost}</td>
        </tr>
        <tr>
          <td>Prix total :</td>
          <td>${requestScope.USER_CART.totalPrice}</td>
        </tr>
      </table>
    </fieldset>
  </body>
</html>
