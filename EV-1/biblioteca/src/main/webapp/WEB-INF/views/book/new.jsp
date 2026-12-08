<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Reservar Libro</title>
</head>
<body>

    <h1>Reservar Libro</h1>

    <form action="${pageContext.request.contextPath}/books/create" method="POST">
        <p>
            <label for="title">Título del Libro:</label><br>
            <input type="text" id="title" name="title" required />
        </p>

        <p>
            <label for="author">Autor:</label><br>
            <input type="text" id="author" name="author" required />
        </p>

        <p>
            <button type="submit">Reservar</button>
            <a href="${pageContext.request.contextPath}/books">Cancelar</a>
        </p>
    </form>

</body>
</html>