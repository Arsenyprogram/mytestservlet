<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html>
<head>
  <title>Регистрация</title>
  <link rel="stylesheet" type="text/css" href="/static/css/register.css">
</head>
<body>
<div class="container">
  <h2>Регистрация</h2>

  <c:if test="${not empty error}">
    <div class="error-message">${error}</div>
  </c:if>

  <form action="/register" method="post">
    <label for="email">Email:</label>
    <input type="email" name="email" id="email" required>

    <label for="name">Имя:</label>
    <input type="text" name="name" id="name" required>

    <label for="password">Пароль:</label>
    <input type="password" name="password" id="password" required>

    <label for="role">Роль:</label>
    <select name="role" id="role" required>
      <option value="USER">Пользователь</option>
      <option value="PSYCHOLOGIST">Психолог</option>
    </select>

    <button type="submit">Зарегистрироваться</button>
  </form>
  <a href="/login">Уже есть аккаунт?</a>
</div>
</body>
</html>
