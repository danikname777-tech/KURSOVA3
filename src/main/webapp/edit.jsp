<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Редагування анкети</title></head>
<body>
<h2>Редагування власної анкети</h2>
<form action="app" method="post">
    <input type="hidden" name="action" value="update">

    <label>Ключові слова:</label><br>
    <input type="text" name="keywords" value="${profile.keywords}"><br><br>

    <label>Відкрита інформація:</label><br>
    <textarea name="publicInfo">${profile.publicInfo}</textarea><br><br>

    <label>Закрита інформація:</label><br>
    <textarea name="privateInfo">${profile.privateInfo}</textarea><br><br>

    <button type="submit">Зберегти</button>
</form>
<br><a href="app">На головну</a>
</body>
</html>