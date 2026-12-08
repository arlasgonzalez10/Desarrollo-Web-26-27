<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Valorar Libro</title>
</head>
<body>

    <h1>Valorar</h1>

    <form action="${pageContext.request.contextPath}/books/update" method="POST">
        <input type="hidden" name="id" value="${book.id}" />

        <p>
            <label>Título:</label><br>
            <input type="text" value="${book.title}" disabled />
        </p>

        <p>
            <label>Autor:</label><br>
            <input type="text" value="${book.author}" disabled />
        </p>

        <p>
            <label for="rating">Valoración / Opinión:</label><br>
            <textarea id="rating" name="rating">${book.rating}</textarea>
        </p>

        <p>
            <button type="submit">Guardar Valoración</button>
            <a href="${pageContext.request.contextPath}/books">Cancelar</a>
        </p>
    </form>

</body>
</html>