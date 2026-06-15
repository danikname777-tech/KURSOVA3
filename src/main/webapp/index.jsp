<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Сайт знайомств - Пошук</title></head>
<body>
<h2>Пошук анкет</h2>
<a href="app?action=edit">Редагувати власну анкету</a><br><br>

<form action="app" method="get">
    <input type="text" name="keyword" placeholder="Ключові слова...">
    <button type="submit">Шукати</button>
</form>

<table border="1">
    <tr><th>Ім'я</th><th>Ключові слова</th><th>Дія</th></tr>
    <c:forEach var="p" items="${profiles}">
        <tr>
            <td>${p.username}</td>
            <td>${p.keywords}</td>
            <td><a href="app?action=view&id=${p.id}">Переглянути</a></td>
        </tr>
    </c:forEach>
</table>
</body>
</html>