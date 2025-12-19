<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html>
<head>
  <title>Профиль</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/static/css/profile.css">
  <script>
    window.contextPath = '${pageContext.request.contextPath}';
  </script>
</head>
<body>
<div class="container">
  <h2>Ваш профиль</h2>

  <p><strong>Email:</strong> ${user.email}</p>
  <p><strong>Имя:</strong> ${user.name}</p>

  <img id="avatarImg"
       src="${not empty user.avatarPath ? user.avatarPath : ''}"
       width="150" height="150" alt="Аватар">

  <div id="uploadStatus"></div>

  <form id="avatarForm" enctype="multipart/form-data" method="post">
    <input type="file" name="avatar" accept="image/*" required>
    <button type="submit">Загрузить</button>
  </form>

  <a href="/">Главная</a>
  <a href="/appointments">Мои записи</a>
  <a href="/appointments/new">Записаться на прием</a>
  <a href="/logout">Выйти</a>
</div>

<script src="${pageContext.request.contextPath}/static/js/profile.js"></script>
</body>
</html>
