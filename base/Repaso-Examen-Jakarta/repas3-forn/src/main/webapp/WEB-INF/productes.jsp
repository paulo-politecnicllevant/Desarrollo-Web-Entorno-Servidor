<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<fmt:setLocale value="ca_ES"/>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Forn de Can Joan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<%@ include file="barra.jspf" %>

<h1>Forn de Can Joan</h1>

<table>
    <tr>
        <th>Producte</th>
        <th>Preu</th>
        <th></th>
    </tr>
    <c:forEach items="${productes}" var="p">
        <tr>
            <td><c:out value="${p.nom}"/></td>
            <td><fmt:formatNumber value="${p.preu}" type="currency" currencyCode="EUR"/></td>
            <td>
                <form action="${pageContext.request.contextPath}/afegeix" method="post">
                    <input type="hidden" name="id" value="<c:out value='${p.id}'/>">
                    <button>Afegir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
