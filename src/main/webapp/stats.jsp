<%@ page import="com.retrokey.model.GameResult" %>
    <%@ page import="java.util.List" %>
        <%@ page contentType="text/html;charset=UTF-8" language="java" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Game Stats - RetroKey</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
                <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
                <link rel="stylesheet"
                    href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.7.2/font/bootstrap-icons.css">
            </head>

            <body>

                <nav class="navbar navbar-expand-lg navbar-dark mb-4">
                    <div class="container">
                        <a class="navbar-brand brand-logo" href="#">RETRO KEY +</a>
                        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                            data-bs-target="#navbarNav">
                            <span class="navbar-toggler-icon"></span>
                        </button>
                        <div class="collapse navbar-collapse" id="navbarNav">
                            <ul class="navbar-nav me-auto">
                                <li class="nav-item"><a class="nav-link"
                                        href="${pageContext.request.contextPath}/dashboard.jsp">DASHBOARD</a></li>
                                <li class="nav-item"><a class="nav-link active" href="#">GAME STATS</a></li>
                            </ul>
                            <ul class="navbar-nav">
                                <li class="nav-item"><a class="nav-link"
                                        href="${pageContext.request.contextPath}/index.jsp">LOGOUT</a></li>
                            </ul>
                        </div>
                    </div>
                </nav>

                <div class="container">
                    <div class="card">
                        <div class="card-header d-flex justify-content-between align-items-center py-3">
                            <h4 class="mb-0 d-flex align-items-center" style="color: var(--neon-purple);">
                                <i class="bi bi-trophy-fill me-2"></i> TOP 10 HIGH SCORES
                            </h4>
                            <a href="${pageContext.request.contextPath}/dashboard.jsp"
                                class="btn btn-outline-light px-4" style="border-color: var(--glass-border);">
                                <i class="bi bi-arrow-left me-2"></i> BACK TO DASHBOARD
                            </a>
                        </div>
                        <div class="card-body p-0">
                            <div class="table-responsive">
                                <table class="table table-hover mb-0 align-middle">
                                    <thead>
                                        <tr>
                                            <th class="py-3 ps-4">RANK</th>
                                            <th class="py-3">PLAYER ID</th>
                                            <th class="py-3">SCORE</th>
                                            <th class="py-3">ACCURACY</th>
                                            <th class="py-3">DATE</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% List<GameResult> topScores = (List<GameResult>)
                                                request.getAttribute("topScores");
                                                if (topScores != null && !topScores.isEmpty()) {
                                                int rank = 1;
                                                for (GameResult result : topScores) {
                                                String rowClass = "";
                                                String rankColor = "var(--text-secondary)";
                                                String rankIcon = "";

                                                if (rank == 1) {
                                                rowClass = "fw-bold";
                                                rankColor = "#FFD700"; // Gold
                                                rankIcon = "<i class='bi bi-trophy-fill text-warning me-1'></i>";
                                                } else if (rank == 2) {
                                                rankColor = "#C0C0C0"; // Silver
                                                rankIcon = "<i class='bi bi-award-fill text-secondary me-1'></i>";
                                                } else if (rank == 3) {
                                                rankColor = "#CD7F32"; // Bronze
                                                rankIcon = "<i class='bi bi-award text-danger me-1'></i>";
                                                }

                                                String progressStyle = "width: " + result.getAccuracy() + "%;";
                                                String barColor = "bg-success";
                                                if (result.getAccuracy() < 50) { barColor="bg-danger" ; } else if
                                                    (result.getAccuracy() < 80) { barColor="bg-warning" ; } String
                                                    rankStyle="color: " + rankColor + "; font-size: 1.1rem;" ; %>
                                                    <tr class="<%= rowClass %>">
                                                        <td class="ps-4" style="<%= rankStyle %>">
                                                            <%= rankIcon %>#<%= rank++ %>
                                                        </td>
                                                        <td>PLAYER <%= result.getPlayerId() %>
                                                        </td>
                                                        <td
                                                            style="color: var(--neon-cyan); font-family: 'Orbitron', sans-serif; font-size: 1.2rem;">
                                                            <%= result.getScore() %>
                                                        </td>
                                                        <td style="width: 25%;">
                                                            <div class="d-flex align-items-center">
                                                                <div class="progress flex-grow-1 me-2"
                                                                    style="height: 8px; background: rgba(255,255,255,0.1);">
                                                                    <div class="progress-bar <%= barColor %>"
                                                                        role="progressbar" style="<%= progressStyle %>"
                                                                        aria-valuenow="<%= result.getAccuracy() %>"
                                                                        aria-valuemin="0" aria-valuemax="100">
                                                                    </div>
                                                                </div>
                                                                <span class="small text-muted">
                                                                    <%= String.format("%.0f%%", result.getAccuracy()) %>
                                                                </span>
                                                            </div>
                                                        </td>
                                                        <td style="color: var(--text-secondary);">
                                                            <%= result.getPlayedAt() %>
                                                        </td>
                                                    </tr>
                                                    <% } } else { %>
                                                        <tr>
                                                            <td colspan="5" class="text-center py-5"
                                                                style="color: var(--text-secondary);">
                                                                <i class="bi bi-controller display-4 d-block mb-3"
                                                                    style="opacity: 0.5;"></i>
                                                                NO GAMES PLAYED YET!
                                                            </td>
                                                        </tr>
                                                        <% } %>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
            </body>

            </html>