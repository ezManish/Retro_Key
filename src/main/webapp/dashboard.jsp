<%@ page import="com.retrokey.dao.WordDAO" %>
    <%@ page import="com.retrokey.model.Word" %>
        <%@ page import="java.util.List" %>
            <%@ page contentType="text/html;charset=UTF-8" language="java" %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Admin Dashboard - RetroKey</title>
                    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
                        rel="stylesheet">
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
                            <a class="navbar-brand" href="#">RETRO KEY</a>
                            <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                                data-bs-target="#navbarNav">
                                <span class="navbar-toggler-icon"></span>
                            </button>
                            <div class="collapse navbar-collapse" id="navbarNav">
                                <ul class="navbar-nav me-auto">
                                    <li class="nav-item"><a class="nav-link active" href="#">Dashboard</a></li>
                                    <li class="nav-item"><a class="nav-link"
                                            href="${pageContext.request.contextPath}/admin/stats">Game Stats</a></li>
                                </ul>
                                <ul class="navbar-nav">
                                    <li class="nav-item"><a class="nav-link"
                                            href="${pageContext.request.contextPath}/index.jsp">Logout</a></li>
                                </ul>
                            </div>
                        </div>
                    </nav>

                    <div class="container">
                        <div class="row">
                            <!-- Add Word Card -->
                            <div class="col-md-4 mb-4">
                                <div class="card shadow-sm">
                                    <div class="card-header bg-primary text-white">
                                        <h5 class="card-title mb-0">Add New Word</h5>
                                    </div>
                                    <div class="card-body">
                                        <form action="${pageContext.request.contextPath}/admin/addWord" method="post">
                                            <div class="mb-3">
                                                <label class="form-label">Word</label>
                                                <input type="text" name="word" class="form-control"
                                                    placeholder="e.g. JAVA" required>
                                            </div>
                                            <div class="mb-3">
                                                <label class="form-label">Difficulty</label>
                                                <select name="difficulty" class="form-select">
                                                    <option value="EASY">EASY</option>
                                                    <option value="MEDIUM">MEDIUM</option>
                                                    <option value="HARD">HARD</option>
                                                </select>
                                            </div>
                                            <button type="submit" class="btn btn-success w-100">Add Word</button>
                                        </form>
                                    </div>
                                </div>
                            </div>

                            <!-- Word List -->
                            <div class="col-md-8">
                                <div class="card shadow-sm">
                                    <div class="card-header bg-white">
                                        <h5 class="card-title mb-0">Word Bank</h5>
                                    </div>
                                    <div class="card-body p-0">
                                        <div class="table-responsive">
                                            <table class="table table-striped table-hover mb-0">
                                                <thead class="table-dark">
                                                    <tr>
                                                        <th>ID</th>
                                                        <th>Word</th>
                                                        <th>Difficulty</th>
                                                        <th>Action</th>
                                                    </tr>
                                                </thead>
                                                <tbody>
                                                    <% WordDAO wordDAO=new WordDAO(); List<Word> words =
                                                        wordDAO.getAllWords();
                                                        for (Word word : words) {
                                                        String badgeClass = "bg-secondary";
                                                        if (word.getDifficulty() == Word.Difficulty.EASY) badgeClass =
                                                        "bg-success";
                                                        else if (word.getDifficulty() == Word.Difficulty.MEDIUM)
                                                        badgeClass = "bg-warning text-dark";
                                                        else if (word.getDifficulty() == Word.Difficulty.HARD)
                                                        badgeClass = "bg-danger";
                                                        %>
                                                        <tr>
                                                            <td>
                                                                <%= word.getId() %>
                                                            </td>
                                                            <td><strong>
                                                                    <%= word.getText() %>
                                                                </strong></td>
                                                            <td><span class="badge <%= badgeClass %>">
                                                                    <%= word.getDifficulty() %>
                                                                </span></td>
                                                            <td>
                                                                <form
                                                                    action="${pageContext.request.contextPath}/admin/removeWord"
                                                                    method="post" style="display:inline;">
                                                                    <input type="hidden" name="id"
                                                                        value="<%= word.getId() %>">
                                                                    <button type="submit"
                                                                        class="btn btn-sm btn-outline-danger">Delete</button>
                                                                </form>
                                                            </td>
                                                        </tr>
                                                        <% } %>
                                                </tbody>
                                            </table>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
                </body>

                </html>