<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Профиль психолога</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/static/css/psychologist-profile.css">
</head>
<body>
<div class="container">
    <h2>Профиль психолога</h2>

    <c:choose>
        <c:when test="${not empty psychologist}">
            <form method="post" action="/psychologist/profile">
                <img id="avatarImg"
                     src="${not empty user.avatarPath ? user.avatarPath : ''}"
                     width="150" height="150" alt="Аватар">

                <label for="name">Имя:</label>
                <input type="text" id="name" name="name" value="${psychologist.name}" disabled>

                <label for="experience">Опыт:</label>
                <input type="text" id="experience" name="experience" value="${psychologist.experience}" required>

                <label for="cost">Стоимость (руб.):</label>
                <input type="number" id="cost" name="cost" value="${psychologist.cost}" step="0.01" required>

                <label>Подтверждён:</label>
                <input type="checkbox" disabled <c:if test="${psychologist.verified}">checked</c:if>>

                <button type="submit">Сохранить</button>
            </form>
        </c:when>

        <c:otherwise>
            <p>У вас ещё нет карточки психолога. Заполните данные:</p>
            <form method="post" action="/psychologist/profile">
                <label for="name">Имя:</label>
                <input type="text" id="name" name="name" value="${user.name}" disabled>

                <label for="experience">Опыт:</label>
                <input type="text" id="experience" name="experience" required>

                <label for="cost">Стоимость (руб.):</label>
                <input type="number" id="cost" name="cost" step="0.01" required>

                <button type="submit">Создать карточку</button>
            </form>
        </c:otherwise>
    </c:choose>

    <a href="/">На главную</a>
    <a href="/logout">Выйти</a>
</div>
</body>
</html>
