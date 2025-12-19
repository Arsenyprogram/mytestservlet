<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
  <title>Вход</title>
  <link rel="stylesheet" type="text/css" href="/static/css/login.css">

</head>
<body>
<div class="container">
  <h2>Вход</h2>

  <c:if test="${not empty error}">
    <div class="error-message">${error}</div>
  </c:if>

  <form method="post" action="/login">
    <label for="email">Email:</label>
    <input type="email" name="email" id="email" required>

    <label for="password">Пароль:</label>
    <input type="password" name="password" id="password" required>

    <button type="submit">Войти</button>
  </form>

  <p style="text-align: center; margin-top: 15px;">
    <a href="/register">Зарегистрироваться</a>
  </p>
</div>
</body>
</html>
