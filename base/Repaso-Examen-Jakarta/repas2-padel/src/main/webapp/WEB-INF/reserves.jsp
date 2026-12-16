<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Pistes de pàdel</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>Poliesportiu municipal · Reserves d'avui</nav>

<h1>Pistes de pàdel</h1>

<c:choose>
    <c:when test="${empty reserves}">
        <p>Avui no hi ha cap reserva.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Pista</th>
                <th>Hora</th>
                <th>Nom</th>
                <th></th>
            </tr>
            <c:forEach items="${reserves}" var="r">
                <tr>
                    <td>${r.pista}</td>
                    <td>${r.hora}:00</td>
                    <td><c:out value="${r.nom}"/></td>
                    <td>
                        <%-- Anul·lar canvia les dades: un formulari POST, no un enllaç --%>
                        <form action="${pageContext.request.contextPath}/anula" method="post">
                            <input type="hidden" name="id" value="${r.id}">
                            <button class="secundari">Anul·lar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<h2>Nova reserva</h2>

<%-- Només hi ha errors si el Servlet ha fet forward després d'un POST incorrecte --%>
<c:if test="${not empty errors}">
    <ul class="errors">
        <c:forEach items="${errors}" var="error">
            <li><c:out value="${error}"/></li>
        </c:forEach>
    </ul>
</c:if>

<%-- novalidate: el navegador no comprova res, i així podeu provar què fa el servidor amb dades dolentes --%>
<form action="${pageContext.request.contextPath}/reserves" method="post" class="targeta" novalidate>
    <p>
        <label for="nom">Nom</label>
        <%-- Si torna amb errors, el que s'havia escrit hi continua: l'atribut nova --%>
        <input type="text" id="nom" name="nom" value="<c:out value='${nova.nom}'/>">
    </p>
    <p>
        <label for="pista">Pista</label>
        <select id="pista" name="pista">
            <option value="1" ${nova.pista == 1 ? 'selected' : ''}>Pista 1</option>
            <option value="2" ${nova.pista == 2 ? 'selected' : ''}>Pista 2</option>
        </select>
    </p>
    <p>
        <label for="hora">Hora</label>
        <select id="hora" name="hora">
            <c:forEach begin="9" end="21" var="h">
                <option value="${h}" ${nova.hora == h ? 'selected' : ''}>${h}:00</option>
            </c:forEach>
        </select>
    </p>
    <button>Reservar</button>
</form>
</body>
</html>
