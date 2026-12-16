<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Nou llibre</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/llibres">← Tots els llibres</a>
</nav>

<h1>Nou llibre</h1>

<c:if test="${not empty errors}">
    <ul class="errors">
        <c:forEach items="${errors}" var="error">
            <li><c:out value="${error}"/></li>
        </c:forEach>
    </ul>
</c:if>

<form action="${pageContext.request.contextPath}/nou" method="post" class="targeta" novalidate>
    <p>
        <label for="titol">Títol</label>
        <input type="text" id="titol" name="titol" value="<c:out value='${llibre.titol}'/>">
    </p>
    <p>
        <label for="autor">Autor</label>
        <input type="text" id="autor" name="autor" value="<c:out value='${llibre.autor}'/>">
    </p>
    <p>
        <label for="any">Any</label>
        <input type="number" id="any" name="any" value="${llibre.any}">
    </p>
    <button>Crear</button>
</form>
</body>
</html>
