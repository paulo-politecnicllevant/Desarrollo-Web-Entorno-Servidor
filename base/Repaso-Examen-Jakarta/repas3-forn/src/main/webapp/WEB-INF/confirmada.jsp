<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<fmt:setLocale value="ca_ES"/>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Comanda confirmada</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<%@ include file="barra.jspf" %>

<h1>Comanda confirmada</h1>

<c:set var="comanda" value="${sessionScope.comanda}"/>
<p class="ok">
    Gràcies, <c:out value="${sessionScope.usuari}"/>! La vostra comanda de ${comanda.unitats} unitats
    puja <fmt:formatNumber value="${comanda.total}" type="currency" currencyCode="EUR"/>.
</p>

<ul>
    <c:forEach items="${comanda.linies}" var="l">
        <li>${l.quantitat} × <c:out value="${l.producte.nom}"/></li>
    </c:forEach>
</ul>
</body>
</html>
