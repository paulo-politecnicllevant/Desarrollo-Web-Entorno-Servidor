<%@ page contentType="text/html;charset=UTF-8" %>
<%-- La vista no fa servir la sessió: l'usuari li arriba com a atribut de la petició --%>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Excursions</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>
    <c:choose>
        <c:when test="${empty usuari}">
            <a href="${pageContext.request.contextPath}/login">Entrar</a>
        </c:when>
        <c:otherwise>
            Hola, <c:out value="${usuari}"/> ·
            <a href="${pageContext.request.contextPath}/socis/nova">Nova excursió</a>
            <form action="${pageContext.request.contextPath}/logout" method="post">
                <button class="secundari">Sortir</button>
            </form>
        </c:otherwise>
    </c:choose>
</nav>

<h1>Excursions del club</h1>

<table>
    <tr>
        <th>Dia</th>
        <th>Excursió</th>
        <th>Zona</th>
        <th>Places</th>
        <th></th>
    </tr>
    <c:forEach items="${excursions}" var="e">
        <tr>
            <td>${e.diaText}</td>
            <td><c:out value="${e.nom}"/></td>
            <td><c:out value="${e.zona}"/></td>
            <td>
                <c:choose>
                    <c:when test="${e.completa}"><span class="etiqueta">Completa</span></c:when>
                    <c:otherwise>${e.lliures} lliures</c:otherwise>
                </c:choose>
            </td>
            <td>
                <%-- El botó només el veu qui ha entrat, i només si queden places.
                     Amagar-lo no protegeix res: el filtre i el model ho tornen a comprovar --%>
                <c:if test="${not empty usuari and not e.completa}">
                    <form action="${pageContext.request.contextPath}/socis/apunta" method="post">
                        <input type="hidden" name="id" value="${e.id}">
                        <button>Apuntar-me</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
