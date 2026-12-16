<%@ page contentType="text/html;charset=UTF-8" %>
<%-- Aquesta vista no fa servir la sessió. Sense això, la JSP en crearia una per a cada visitant --%>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Platges</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/src/main/webapp/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/platges">Totes les platges</a>
    <a href="${pageContext.request.contextPath}/estat">Estat (text pla)</a>
</nav>

<h1>Platges de Mallorca</h1>

<%-- GET: filtrar no canvia res, i així la URL /platges?municipi=Capdepera es pot copiar o guardar --%>
<form action="${pageContext.request.contextPath}/platges" method="get">
    <label for="municipi">Municipi</label>
    <select id="municipi" name="municipi">
        <option value="" id="platja">Tots</option>
        <%-- PART 2 (a). Un <option> per a cada municipi de l'atribut municipis.
             El que ha triat l'usuari (l'atribut municipi) ha de dur selected --%>
    </select>
    <button>Filtrar</button>
</form>

<h2>Platges</h2>
<%-- PART 2 (b). Si la llista platges és buida: «No hi ha cap platja.»
     Si no, una taula amb una fila per platja: el nom (enllaç a la fitxa), el municipi, la bandera blava (Sí / No)
     i l'ocupació (60 %). Si és plena, darrere l'ocupació: <span class="etiqueta">Plena</span> --%>

</body>
</html>
