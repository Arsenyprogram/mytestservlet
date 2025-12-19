<%@ page isELIgnored="false" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
  <title>Новая запись</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/static/css/new-appointment.css">
</head>
<body>
<div class="container">
  <h2>Запись к психологу</h2>

  <form method="post">
    <label for="psychologistId">Психолог:</label>
    <select name="psychologistId" id="psychologistId" required>
      <c:forEach var="psy" items="${psychologists}">
        <option value="${psy.id}">${psy.name} (Опыт: ${psy.experience} лет, Цена: ${psy.cost} руб.)</option>
      </c:forEach>
    </select>

    <label for="dateTime">Дата и время:</label>
    <input type="datetime-local" id="dateTime" name="dateTime" required>

    <button type="submit">Записаться</button>
  </form>

  <br>
  <a href="/appointments">Мои записи</a>
  <a href="/">На главную</a>
</div>
</body>
</html>
