<%@ page contentType="text/html;charset=UTF-8" %>
<%-- Aquesta vista no fa servir la sessió. Sense això, la JSP en crearia una per a cada visitant --%>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Platges</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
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
        <option value="">Tots</option>
        <c:forEach items="${municipis}" var="m">
            <%-- El municipi triat (l'atribut municipi del Servlet) surt seleccionat --%>
            <option value="<c:out value='${m}'/>" ${m == municipi ? 'selected' : ''}><c:out value="${m}"/></option>
        </c:forEach>
    </select>
    <button>Filtrar</button>
</form>

<h2>Platges</h2>
<c:choose>
    <c:when test="${empty platges}">
        <p>No hi ha cap platja.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Platja</th>
                <th>Municipi</th>
                <th>Bandera blava</th>
                <th>Ocupació</th>
            </tr>
            <c:forEach items="${platges}" var="p">
                <%-- c:url hi posa davant el context (/platges), i c:param codifica el valor per a la URL --%>
                <c:url var="fitxa" value="/platja">
                    <c:param name="id" value="${p.id}"/>
                </c:url>
                <tr>
                    <%-- c:out escapa & < > " ': «S'Illot & Cala Morlanda» arriba com a S&#039;Illot &amp; ... --%>
                    <td><a href="${fitxa}"><c:out value="${p.nom}"/></a></td>
                    <td><c:out value="${p.municipi}"/></td>
                    <td>${p.banderaBlava ? 'Sí' : 'No'}</td>
                    <td>
                        ${p.ocupacio} %
                        <c:if test="${p.plena}"><span class="etiqueta">Plena</span></c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>
</body>
</html>
