<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />

<h2>Nueva Incidencia</h2>

<form action="${pageContext.request.contextPath}/incidents/create" method="post">

    <label for="classroom">Aula </label>
    <input type="text" id="classroom" name="classroom" required><br><br>

    <label for="description">Descripción </label>
    <textarea id="description" name="description" required></textarea><br><br>

    <input type="submit" value="Crear incidencia">
    <a href="${pageContext.request.contextPath}/incidents">Cancelar</a>

</form>