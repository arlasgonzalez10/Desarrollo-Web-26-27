<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Incidencias</title>
</head>
<body>

    <jsp:include page="/WEB-INF/views/partials/header.jsp" />

    <h2>Listado de Incidencias</h2>

    <p>
        <a href="${pageContext.request.contextPath}/incidents/new">Registrar Nueva Incidencia</a>
    </p>

    <c:choose>
        <c:when test="${not empty incidents}">
            <table border="1">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Aula</th>
                        <th>Descripción</th>
                        <th>Fecha Apertura</th>
                        <th>Estado</th>
                        <th>Resolución</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${incidents}" var="incident">
                        <tr>
                            <td>${incident.id}</td>
                            <td>${incident.classroom}</td>
                            <td>${incident.description}</td>
                            <td>${incident.createdDate}</td>
                            <td>${incident.status}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty incident.resolution}">
                                        ${incident.resolution}
                                    </c:when>
                                    <c:otherwise>
                                        Pendiente de revisión
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/incidents/edit?id=${incident.id}">Resolver</a>

                                <!-- El botón Eliminar solo se muestra si el estado es RESUELTA -->
                                <c:if test="${incident.status == 'RESUELTA'}">
                                    <form action="${pageContext.request.contextPath}/incidents/delete" method="POST" style="display:inline;">
                                        <input type="hidden" name="id" value="${incident.id}" />
                                        <button type="submit">Eliminar</button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p>No hay incidencias registradas en este momento.</p>
        </c:otherwise>
    </c:choose>

</body>
</html>