<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Анкета: ${profile.username}</title></head>
<body>
<h2>Анкета користувача: ${profile.username}</h2>
<p><b>Ключові слова:</b> ${profile.keywords}</p>
<p><b>Відкрита інформація:</b> ${profile.publicInfo}</p>

<c:if test="${canViewPrivate}">
    <p style="color: red;"><b>Закрита інформація:</b> ${profile.privateInfo}</p>
</c:if>

<c:if test="${profile.id != sessionScope.currentUserId}">
    <form action="app" method="post">
        <input type="hidden" name="action" value="invite">
        <input type="hidden" name="targetId" value="${profile.id}">
        <button type="submit">Відправити запрошення</button>
    </form>
</c:if>

<br><a href="app">Повернутися до списку</a>
</body>
</html>