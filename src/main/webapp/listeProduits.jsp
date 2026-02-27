<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des produits</title>
</head>
<body>
<h1>Liste des produits</h1>

<table border="1">
    <tr>
        <th>Id</th>
        <th>Nom</th>
        <th>Prix</th>
    </tr>
    <c:forEach var="p" items="${produits}">
        <tr>
            <td>${p.id}</td>
            <td>${p.nom}</td>
            <td>${p.prix}</td>
        </tr>
    </c:forEach>
</table>

<br>
<a href="ajouterProduit.jsp">Ajouter un produit</a>
</body>
</html>