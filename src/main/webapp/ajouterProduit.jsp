<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ajouter un produit</title>
</head>
<body>
<h1>Ajouter un nouveau produit</h1>

<form method="post" action="ajouter">
    <label>Id : <input type="number" name="id" required /></label><br><br>
    <label>Nom : <input type="text" name="nom" required /></label><br><br>
    <label>Prix : <input type="number" name="prix" step="0.01" required /></label><br><br>
    <input type="submit" value="Ajouter" />
</form>

<br>
<a href="lister">Retour à la liste</a>
</body>
</html>