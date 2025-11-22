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
                <style>
                    .navbar-brand {
                        font-family: 'Courier New', monospace;
                        font-weight: bold;
                        color: #d63384 !important;
                    }
                </style>
            </head>

            <body class="bg-light">
                <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
                    <div class="container">
                        <a class="navbar-brand" href="#">RETRO KEY +</a>
                        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                            data-bs-target="#navbarNav">
                            <span class="navbar-toggler-icon"></span>
                        </button>
                        <div class="collapse navbar-collapse" id="navbarNav">
                            <ul class="navbar-nav me-auto">
                                <li class="nav-item"><a class="nav-link"
                                        href="${pageContext.request.contextPath}/dashboard.jsp">Dashboard</a></li>
                                <li class="nav-item"><a class="nav-link active" href="#">Game Stats</a></li>
                            </ul>
                            <ul class="navbar-nav">
                                <li class="nav-item"><a class="nav-link"
                                        href="${pageContext.request.contextPath}/index.jsp">Logout</a></li>
                            </ul>
                        </div>
                    </div>
                </nav>
                <div class="container">
                    <div class="card shadow-sm">
                        <div class="card-header bg-info text-white d-flex justify-content-between align-items-center">
                            <h4 class="mb-0">Top 10 High Scores</h4>
                            <a href="${pageContext.request.contextPath}/dashboard.jsp" class="btn btn-sm btn-light">Back
                                to Dashboard</a>
                        </div>
                        <div class="card-body p-0">
                            <div class="table-responsive">
                                <table class="table table-hover mb-0">
                                    <thead class="table-light">
                                        <tr>
                                            <th>Rank</th>
                                            <th>Player ID</th>
                                            <th>Score</th>
                                            <th>Accuracy</th>
                                            <th>Date</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% List<GameResult> topScores = (List<GameResult>)
                                                request.getAttribute("topScores");
                                                if (topScores != null && !topScores.isEmpty()) {
                                                int rank = 1;
                                                for (GameResult result : topScores) {
                                                String rowClass = "";
                                                if (rank == 1) rowClass = "table-warning fw-bold";
                                                else if (rank == 2) rowClass = "table-secondary";
                                                else if (rank == 3) rowClass = "table-danger";
                                                String progressStyle = "width: " + result.getAccuracy() + "%;";
                                                %>
                                                <tr class="<%= rowClass %>">
                                                    <td>#<%= rank++ %>
                                                    </td>
                                                    <td>Player <%= result.getPlayerId() %>
                                                    </td>
                                                    <td>
                                                        <%= result.getScore() %>
                                                    </td>
                                                    <td>
                                                        <div class="progress" style="height: 20px;">
                                                            <div class="progress-bar bg-success" role="progressbar"
                                                                style="<%= progressStyle %>"
                                                                aria-valuenow="<%= result.getAccuracy() %>"
                                                                aria-valuemin="0" aria-valuemax="100">
                                                                <%= String.format("%.1f%%", result.getAccuracy()) %>
                                                            </div>
                                                        </div>
                                                    </td>
                                                    <td>
                                                        <%= result.getPlayedAt() %>
                                                    </td>
                                                </tr>
                                                <% } } else { %>
                                                    <tr>
                                                        <td colspan="5" class="text-center py-4">No games played yet!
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