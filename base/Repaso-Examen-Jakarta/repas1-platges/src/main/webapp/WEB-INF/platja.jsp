<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title><c:out value="${platja.nom}"/></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/src/main/webapp/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/platges">← Totes les platges</a>
</nav>

<h1><c:out value="${platja.nom}"/></h1>

<dl>
    <dt>Municipi</dt>
    <dd><c:out value="${platja.municipi}"/></dd>

    <dt>Bandera blava</dt>
    <dd>${platja.banderaBlava ? 'Sí' : 'No'}</dd>

    <dt>Ocupació</dt>
    <dd>
        ${platja.ocupacio} %
        <c:if test="${platja.plena}"><span class="etiqueta">Plena</span></c:if>
    </dd>
</dl>
</body>
</html>
