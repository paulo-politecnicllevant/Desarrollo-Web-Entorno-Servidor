<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title><c:out value="${llibre.titol}"/></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/llibres">← Tots els llibres</a>
</nav>

<h1><c:out value="${llibre.titol}"/></h1>

<dl>
    <dt>Autor</dt>
    <dd><c:out value="${llibre.autor}"/></dd>

    <dt>Any</dt>
    <dd>${llibre.any}</dd>

    <dt>Estat</dt>
    <dd>${llibre.prestat ? 'Prestat' : 'A la biblioteca'}</dd>
</dl>
</body>
</html>
