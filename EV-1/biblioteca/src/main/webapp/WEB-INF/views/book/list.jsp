<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mis Libros Reservados</title>
</head>
<body>

    <!-- Incluimos la cabecera con el botón de Desconectar -->
    <jsp:include page="/WEB-INF/views/partials/headerBiblioteca.jsp" />

    <h1>Gestión de Reservas de Libros</h1>

    <p>
        <a href="${pageContext.request.contextPath}/books/new">Reservar Nuevo Libro</a>
    </p>

    <c:choose>
        <c:when test="${empty books}">
            <p>No tienes libros reservados en este momento.</p>
        </c:when>
        <c:otherwise>
            <table border="1">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Título</th>
                        <th>Autor</th>
                        <th>Fecha Inicio</th>
                        <th>Fecha Límite</th>
                        <th>Valoración / Reseña</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="book" items="${books}">
                        <tr>
                            <td>${book.id}</td>
                            <td>${book.title}</td>
                            <td>${book.author}</td>
                            <td>${book.startDate}</td>
                            <td>${book.endDate}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty book.rating}">
                                        ${book.rating}
                                    </c:when>
                                    <c:otherwise>
                                        Sin valorar
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/books/edit?id=${book.id}">Valorar</a>
                                
                                <form action="${pageContext.request.contextPath}/books/delete" method="POST" style="display:inline;">
                                    <input type="hidden" name="id" value="${book.id}" />
                                    <button type="submit">Devolver</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</body>
</html>