<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="UTF-8">
    <title>Entrar</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/estils.css">
</head>
<body>
<%@ include file="barra.jspf" %>

<h1>Entrar</h1>

<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>

<form action="${pageContext.request.contextPath}/login" method="post" class="targeta">
    <p>
        <label for="nom">Usuari</label>
        <input type="text" id="nom" name="nom" value="<c:out value='${nom}'/>">
    </p>
    <p>
        <label for="contrasenya">Contrasenya</label>
        <%-- La contrasenya no es torna mai a la pàgina --%>
        <input type="password" id="contrasenya" name="contrasenya">
    </p>
    <button>Entrar</button>
</form>

<p class="apagat">Usuaris de prova: anna / anna123 i marc / marc123.</p>
</body>
</html>
