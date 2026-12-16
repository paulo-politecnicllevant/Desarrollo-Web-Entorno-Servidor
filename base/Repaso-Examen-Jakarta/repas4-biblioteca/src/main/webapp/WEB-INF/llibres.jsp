<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Biblioteca</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/llibres">Tots els llibres</a>
    <a href="${pageContext.request.contextPath}/nou">Nou llibre</a>
</nav>

<h1>Biblioteca de l'institut</h1>

<form action="${pageContext.request.contextPath}/llibres" method="get">
    <input type="search" name="q" value="<c:out value='${q}'/>" placeholder="Títol o autor">
    <button>Cercar</button>
</form>

<h2>Llibres</h2>
<c:choose>
    <c:when test="${empty llibres}">
        <p>No s'ha trobat cap llibre.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Títol</th>
                <th>Autor</th>
                <th>Any</th>
                <th>Estat</th>
                <th></th>
            </tr>
            <c:forEach items="${llibres}" var="l">
                <c:url var="fitxa" value="/llibre">
                    <c:param name="id" value="${l.id}"/>
                </c:url>
                <tr>
                    <td><a href="${fitxa}"><c:out value="${l.titol}"/></a></td>
                    <td><c:out value="${l.autor}"/></td>
                    <td>${l.any}</td>
                    <td>${l.prestat ? 'Prestat' : 'A la biblioteca'}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/prestec" method="post">
                            <input type="hidden" name="id" value="${l.id}">
                            <button>${l.prestat ? 'Retornar' : 'Prestar'}</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/esborra" method="post">
                            <input type="hidden" name="id" value="${l.id}">
                            <button class="secundari">Esborrar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<p class="apagat">Dades: ${origen}</p>
</body>
</html>
