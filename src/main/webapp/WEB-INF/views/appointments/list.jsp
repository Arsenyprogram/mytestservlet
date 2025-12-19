<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page isELIgnored="false" %>

<html>
<head>
  <title>Мои записи</title>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/static/css/appointments.css">
  <script>
    window.contextPath = '${pageContext.request.contextPath}';
  </script>
</head>
<body>
<div class="container">
  <h2>Мои записи</h2>

  <c:if test="${empty appointments}">
    <p>У вас пока нет записей.</p>
  </c:if>

  <c:if test="${not empty appointments}">
    <table>
      <tr>
        <th>Психолог</th>
        <th>Опыт</th>
        <th>Цена</th>
        <th>Дата и время</th>
        <th>Статус</th>
        <th>Действие</th>
      </tr>
      <c:forEach var="app" items="${appointments}">
        <tr id="app-${app.id}">
          <td>${psychologistsMap[app.psychologistId].name}</td>
          <td>${psychologistsMap[app.psychologistId].experience} лет</td>
          <td>${psychologistsMap[app.psychologistId].cost} руб.</td>
          <td>${app.dateTime}</td>
          <td class="status">${app.status}</td>
          <td>
            <c:if test="${app.status == 'Забронирована'}">
              <button class="cancel-btn" data-id="${app.id}">Отменить</button>
            </c:if>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:if>

  <br>
  <a href="/appointments/new">Записаться к психологу</a>
  <a href="/">На главную</a>
</div>

<script src="${pageContext.request.contextPath}/static/js/appointments.js"></script>
</body>
</html>
