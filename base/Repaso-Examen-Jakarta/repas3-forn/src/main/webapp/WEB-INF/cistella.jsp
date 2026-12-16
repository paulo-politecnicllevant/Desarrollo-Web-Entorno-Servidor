<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<fmt:setLocale value="ca_ES"/>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>La cistella</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<%@ include file="barra.jspf" %>

<h1>La cistella</h1>

<%-- La cistella és a la sessió: sessionScope.cistella. Si encara no n'hi ha, és null, i empty també ho detecta --%>
<c:set var="cistella" value="${sessionScope.cistella}"/>
<c:choose>
    <c:when test="${empty cistella or cistella.buida}">
        <p>La cistella és buida.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Producte</th>
                <th>Quantitat</th>
                <th>Subtotal</th>
            </tr>
            <c:forEach items="${cistella.linies}" var="l">
                <tr>
                    <td><c:out value="${l.producte.nom}"/></td>
                    <td>${l.quantitat}</td>
                    <td><fmt:formatNumber value="${l.subtotal}" type="currency" currencyCode="EUR"/></td>
                </tr>
            </c:forEach>
            <tr>
                <th colspan="2">Total</th>
                <th><fmt:formatNumber value="${cistella.total}" type="currency" currencyCode="EUR"/></th>
            </tr>
        </table>

        <%-- Sota /comanda/: si no heu entrat, el filtre vos envia a /login --%>
        <form action="${pageContext.request.contextPath}/comanda/confirma" method="post">
            <p><button>Confirmar la comanda</button></p>
        </form>
        <c:if test="${empty sessionScope.usuari}">
            <p class="apagat">Per confirmar la comanda heu d'entrar.</p>
        </c:if>
    </c:otherwise>
</c:choose>
</body>
</html>
