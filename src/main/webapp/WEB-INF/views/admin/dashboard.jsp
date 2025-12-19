<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Админка PsyHelp</title>
    <script>
        window.contextPath = '${pageContext.request.contextPath}';
    </script>
</head>
<body>
<script src="${pageContext.request.contextPath}/static/js/admin.js"></script>
<header>
    <h1>Админка PsyHelp</h1>
    <a href="/">На главную</a>
</header>

<div class="container">

    <section>
        <h2>Пользователи</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Имя</th>
                <th>Email</th>
                <th>Роль</th>
                <th>Действие</th>
            </tr>
            <c:forEach var="user" items="${users}">
                <tr data-user-id="${user.id}">
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.role}</td>
                    <td>
                        <button class="delete-user">Удалить</button>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </section>

    <section>
        <h2>Психологи</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Имя</th>
                <th>Опыт</th>
                <th>Цена</th>
                <th>Верифицирован</th>
                <th>Действие</th>
            </tr>
            <c:forEach var="psy" items="${psychologists}">
                <tr data-psy-id="${psy.id}">
                    <td>${psy.id}</td>
                    <td>${psy.name}</td>
                    <td>${psy.experience} лет</td>
                    <td>${psy.cost} руб.</td>
                    <td>${psy.verified}</td>
                    <td>
                        <button class="toggle-verify">${psy.verified ? 'Снять верификацию' : 'Верифицировать'}</button>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </section>

</div>
</body>
</html>
