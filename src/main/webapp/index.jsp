<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Книжкова база</title>
    <style>
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 8px; border: 1px solid #ddd; text-align: left; }
    </style>
</head>
<body>
<h1>Додати книгу</h1>
<form action="${pageContext.request.contextPath}/" method="post">
    <input type="hidden" name="action" value="add">
    <input name="title" placeholder="Назва" required>
    <input name="author" placeholder="Автор" required>
    <input type="number" name="year" placeholder="Рік">
    <input name="genre" placeholder="Жанр">
    <input type="number" name="pages" placeholder="Сторінки">
    <textarea name="desc" placeholder="Короткий опис"></textarea>
    <button type="submit">Зберегти</button>
</form>
<hr>
<h1>Список книг</h1>
<table>
    <thead>
    <tr>
        <th>Назва</th>
        <th>Автор</th>
        <th>Рік</th>
        <th>Дії</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="book" items="${books}">
        <tr>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.publishYear}</td>
            <td>
                <a href="${pageContext.request.contextPath}/?action=delete&id=${book.id}">Видалити</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>