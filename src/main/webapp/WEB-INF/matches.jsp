<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Finished Matches</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</head>

<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <div class="nav-toggle">
                <img src="${pageContext.request.contextPath}/images/menu.png" alt="Logo" class="logo">
            </div>
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <div>
            <nav class="nav-links">
                <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
                <a class="nav-link" href="${pageContext.request.contextPath}/matches">Matches</a>
            </nav>
        </div>
    </section>
</header>

<main>
    <div class="container">
        <h1>Matches</h1>

        <!-- 🔍 FILTER (обернули в form) -->
        <form method="get" action="${pageContext.request.contextPath}/matches">
            <div class="input-container">
                <input class="input-filter"
                       name="filter_by_player_name"
                       value="${filter}"
                       placeholder="Filter by name"
                       type="text" />
                <div>
                    <button class="btn-filter" type="submit">Search</button>
                    <a href="${pageContext.request.contextPath}/matches">
                        <button type="button" class="btn-filter">Reset Filter</button>
                    </a>
                </div>
            </div>
        </form>

        <table class="table-matches">
            <tr>
                <th>Player One</th>
                <th>Player Two</th>
                <th>Winner</th>
            </tr>

            <!-- 🔁 динамический список -->
            <c:forEach var="match" items="${matches}">
                <tr>
                    <td>${match.player1.playerName}</td>
                    <td>${match.player2.playerName}</td>
                    <td>
                        <span class="winner-name-td">
                            ${match.winner.playerName}
                        </span>
                    </td>
                </tr>
            </c:forEach>

        </table>

        <!-- 📄 PAGINATION (минимально изменено) -->
        <div class="pagination">

            <!-- prev -->
            <c:if test="${currentPage > 1}">
                <a class="prev"
                   href="${pageContext.request.contextPath}/matches?page=${currentPage - 1}&filter_by_player_name=${filter}">
                    &lt;
                </a>
            </c:if>

            <!-- текущая -->
            <a class="num-page current" href="#">
                ${currentPage}
            </a>

            <!-- next -->
            <a class="next"
               href="${pageContext.request.contextPath}/matches?page=${currentPage + 1}&filter_by_player_name=${filter}">
                &gt;
            </a>

        </div>
    </div>
</main>

<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from
            <a href="https://zhukovsd.github.io/java-backend-learning-course/">
                zhukovsd/java-backend-learning-course
            </a>
            roadmap.
        </p>
    </div>
</footer>
</body>
</html>