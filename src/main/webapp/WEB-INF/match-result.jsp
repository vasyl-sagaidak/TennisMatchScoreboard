<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Match Result</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <nav class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/matches">Matches</a>
        </nav>
    </section>
</header>

<main>
    <div class="container result-container">
        <h1>Match Finished!</h1>

        <div class="winner-box">

            <h2>Winner: <span class="winner-name">${match.winner.playerName}</span></h2>
            <div class="match-result-image"></div>
        </div>

        <section class="score-summary">
            <h3>Final Score</h3>
            <table class="table">
                <thead class="result">
                <tr>
                    <th class="table-text">Player</th>
                    <th class="table-text">Sets</th>
                    <th class="table-text">Games</th>
                </tr>
                </thead>
                <tbody>
                <tr class="${match.winner.playerId == match.player1.playerId ? 'winner-row' : ''}">
                    <td class="table-text">${match.player1.playerName}</td>
                    <td class="table-text">${score.player1Sets}</td>
                    <td class="table-text">${score.player1Games}</td>
                </tr>
                <tr class="${match.winner.playerId == match.player2.playerId ? 'winner-row' : ''}">
                    <td class="table-text">${match.player2.playerName}</td>
                    <td class="table-text">${score.player2Sets}</td>
                    <td class="table-text">${score.player2Games}</td>
                </tr>
                </tbody>
            </table>
        </section>

        <div class="actions">
            <a href="${pageContext.request.contextPath}/new-match"
            class="form-button"
            style="text-decoration: none; display: inline-block; text-align: center;">
                Start New Match
            </a>
        </div>
    </div>
</main>

<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io">zhukovsd/java-backend-learning-course</a> roadmap.</p>
    </div>
</footer>
</body>
</html>