<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Nova excursió</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/excursions">← Totes les excursions</a>
</nav>

<h1>Nova excursió</h1>

<c:if test="${not empty errors}">
    <ul class="errors">
        <c:forEach items="${errors}" var="error">
            <li><c:out value="${error}"/></li>
        </c:forEach>
    </ul>
</c:if>

<form action="${pageContext.request.contextPath}/socis/nova" method="post" class="targeta" novalidate>
    <p>
        <label for="nom">Nom</label>
        <input type="text" id="nom" name="nom" value="<c:out value='${excursio.nom}'/>">
    </p>
    <p>
        <label for="zona">Zona</label>
        <input type="text" id="zona" name="zona" value="<c:out value='${excursio.zona}'/>">
    </p>
    <p>
        <%-- Un LocalDate escrit tal qual és 2027-01-16: el format que vol un <input type="date"> --%>
        <label for="dia">Dia</label>
        <input type="date" id="dia" name="dia" value="${excursio.dia}">
    </p>
    <p>
        <label for="places">Places</label>
        <input type="number" id="places" name="places" value="${excursio.places}">
    </p>
    <button>Crear</button>
</form>
</body>
</html>
