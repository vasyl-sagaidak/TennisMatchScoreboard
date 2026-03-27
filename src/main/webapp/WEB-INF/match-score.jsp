<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Match Score</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300&display=swap" rel="stylesheet">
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
                <%-- Сылка на список завершенных матчей --%>
                <a class="nav-link" href="${pageContext.request.contextPath}/matches">Matches</a>
            </nav>
        </div>
    </section>
</header>
<main>
    <div class="container">
        <h1>Current match</h1>
        <div class="current-match-image"></div>
        <section class="score">
            <table class="table">
                <thead class="result">
                <tr>
                    <th class="table-text">Player</th>
                    <th class="table-text">Sets</th>
                    <th class="table-text">Games</th>
                    <th class="table-text">Points</th>
                    <th class="table-text">Action</th>
                </tr>
                </thead>
                <tbody>
                <%-- Ссылка первого игрока --%>
                <tr class="player1">
                    <td class="table-text">${match.player1.playerName}</td>
                    <td class="table-text">${score.player1Sets}</td>
                    <td class="table-text">${score.player1Games}</td>
                    <td class="table-text">${score.player1Points}</td>
                    <td class="table-text">
                        <form method="post" action="${pageContext.request.contextPath}/match-score?uuid=${param.uuid}">
                        <input type="hidden" name="winner" value="player1">
                        <button type="submit" class="score-btn">Score</button>
                        </form>
                    </td>
                </tr>
                <%-- Ссылка второго игрока --%>
                <tr class="player2">
                    <td class="table-text">${match.player2.playerName}</td>
                    <td class="table-text">${score.player2Sets}</td>
                    <td class="table-text">${score.player2Games}</td>
                    <td class="table-text">${score.player2Points}</td>
                    <td class="table-text">
                        <form method="post" action="${pageContext.request.contextPath}/match-score?uuid=${param.uuid}">
                        <input type="hidden" name="winner" value="player2">
                        <button type="submit" class="score-btn">Score</button>
                        </form>
                    </td>
                </tr>
                </tbody>
            </table>
        </section>
    </div>
</main>
<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a> roadmap.</p>
    </div>
</footer>
</body>
</html>
