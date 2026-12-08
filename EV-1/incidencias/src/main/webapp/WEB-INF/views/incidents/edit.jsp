<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />

<h2>Resolver Incidencia</h2>

<form action="${pageContext.request.contextPath}/incidents/update" method="post">

    <input type="hidden" id="id" name="id" value="${incident.id}">

    <label for="classroom">Aula </label>
    <input type="text" id="classroom" value="${incident.classroom}" disabled><br><br>

    <label for="description">Descripción </label>
    <textarea id="description" disabled>${incident.description}</textarea><br><br>

    <label for="resolution">Resolución </label>
    <textarea id="resolution" name="resolution" required>${incident.resolution}</textarea><br><br>

    <input type="submit" value="Guardar resolución">
    <a href="${pageContext.request.contextPath}/incidents">Cancelar</a>

</form>