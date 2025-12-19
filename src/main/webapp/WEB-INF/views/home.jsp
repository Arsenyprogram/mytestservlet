<%@ page isELIgnored="false" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>


<html>
<head>
    <script>
        window.contextPath = '${pageContext.request.contextPath}';
    </script>

    <title>Главная страница</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/main.css">
</head>
<script src="${pageContext.request.contextPath}/static/js/create-post.js"></script>
<body>
<header>
    <h1>Добро пожаловать на PsyHelp</h1>
</header>

<div class="container">

    <c:choose>
        <c:when test="${not empty user}">
            <p>Привет, <strong>${user.name}</strong>!</p>

            <nav>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/">Главная</a></li>
                    <li><a href="${pageContext.request.contextPath}/profile">Профиль</a></li>

                    <c:if test="${user.role == 'PSYCHOLOGIST'}">
                        <li><a href="${pageContext.request.contextPath}/psychologist/profile">Панель психолога</a></li>
                    </c:if>

                    <c:if test="${user.role == 'ADMIN'}">
                        <li><a href="${pageContext.request.contextPath}/admin/dashboard">Админка</a></li>
                    </c:if>

                    <li><a href="${pageContext.request.contextPath}/logout">Выйти</a></li>
                </ul>
            </nav>
        </c:when>
        <c:otherwise>
            <p>Вы не авторизованы.</p>
            <a href="${pageContext.request.contextPath}/login" class="button">Войти</a>
            <a href="${pageContext.request.contextPath}/register" class="button">Зарегистрироваться</a>
        </c:otherwise>
    </c:choose>

    <hr>

    <section>
        <h2>О нашем сервисе</h2>
        <p>
            На PsyHelp вы можете получить психологическую поддержку, оставлять анонимные посты,
            записываться на консультации и общаться с профессиональными психологами.
        </p>
    </section>

    <c:if test="${not empty user}">
        <section id="create-post" class="create-post">
            <h3>Создать пост</h3>
            <input type="text" id="post-title" placeholder="Заголовок" class="post-input">
            <textarea id="post-content" placeholder="Ваш текст..." class="post-textarea"></textarea>
            <button id="send-post" class="post-button">Опубликовать</button>
        </section>


        <hr>

        <section id="posts">
            <h3>Последние посты</h3>

            <c:forEach var="post" items="${posts}">
                <div class="post">
                    <h4>${post.title}</h4>
                    <p>${post.content}</p>
                    <small>Автор ID: ${post.userId}</small>
                </div>
            </c:forEach>
        </section>
    </c:if>


</div>
</body>
</html>
