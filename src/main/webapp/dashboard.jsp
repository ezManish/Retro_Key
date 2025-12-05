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
                    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
                    <link rel="stylesheet"
                        href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.7.2/font/bootstrap-icons.css">
                </head>

                <body>

                    <nav class="navbar navbar-expand-lg navbar-dark mb-4 sticky-top">
                        <div class="container">
                            <a class="navbar-brand brand-logo" href="#">RETRO KEY +</a>
                            <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                                data-bs-target="#navbarNav">
                                <span class="navbar-toggler-icon"></span>
                            </button>
                            <div class="collapse navbar-collapse" id="navbarNav">
                                <ul class="navbar-nav me-auto">
                                    <li class="nav-item"><a class="nav-link active" href="#">DASHBOARD</a></li>
                                    <li class="nav-item"><a class="nav-link"
                                            href="${pageContext.request.contextPath}/admin/stats">GAME STATS</a></li>
                                </ul>
                                <ul class="navbar-nav">
                                    <li class="nav-item"><a class="nav-link"
                                            href="${pageContext.request.contextPath}/index.jsp">LOGOUT</a></li>
                                </ul>
                            </div>
                        </div>
                    </nav>

                    <div class="container">
                        <div class="row g-4">
                            <!-- Add Word Card -->
                            <div class="col-lg-4">
                                <div class="card h-100">
                                    <div class="card-header py-3">
                                        <h5 class="card-title mb-0 d-flex align-items-center"
                                            style="color: var(--neon-cyan);">
                                            <i class="bi bi-plus-circle me-2"></i> ADD NEW WORD
                                        </h5>
                                    </div>
                                    <div class="card-body">
                                        <form action="${pageContext.request.contextPath}/admin/addWord" method="post">
                                            <div class="mb-4">
                                                <label class="form-label text-uppercase"
                                                    style="letter-spacing: 1px;">Word Text</label>
                                                <input type="text" name="word" class="form-control form-control-lg"
                                                    placeholder="E.G. JAVA" required style="text-transform: uppercase;">
                                            </div>
                                            <div class="mb-4">
                                                <label class="form-label text-uppercase"
                                                    style="letter-spacing: 1px;">Difficulty</label>
                                                <select name="difficulty" class="form-select form-select-lg">
                                                    <option value="EASY">EASY</option>
                                                    <option value="MEDIUM">MEDIUM</option>
                                                    <option value="HARD">HARD</option>
                                                </select>
                                            </div>
                                            <button type="submit" class="btn btn-success w-100 py-3 fw-bold">
                                                <i class="bi bi-database-add me-2"></i> ADD TO DATABASE
                                            </button>
                                        </form>
                                    </div>
                                </div>
                            </div>

                            <!-- Word List -->
                            <div class="col-lg-8">
                                <div class="card h-100">
                                    <div class="card-header py-3 d-flex justify-content-between align-items-center">
                                        <h5 class="card-title mb-0" style="color: var(--neon-pink);">
                                            <i class="bi bi-list-ul me-2"></i> WORD BANK
                                        </h5>
                                        <span class="badge bg-dark border border-secondary">TOTAL: <%=
                                                (request.getAttribute("words") !=null ?
                                                ((List)request.getAttribute("words")).size() : new
                                                WordDAO().getAllWords().size()) %></span>
                                    </div>
                                    <div class="card-body p-0">
                                        <div class="table-responsive" style="max-height: 600px; overflow-y: auto;">
                                            <table class="table table-hover mb-0 align-middle">
                                                <thead
                                                    style="position: sticky; top: 0; z-index: 1; background: var(--bg-panel);">
                                                    <tr>
                                                        <th class="py-3 ps-4">ID</th>
                                                        <th class="py-3">WORD</th>
                                                        <th class="py-3">DIFFICULTY</th>
                                                        <th class="py-3 text-end pe-4">ACTION</th>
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
                                                        badgeClass = "bg-warning";
                                                        else if (word.getDifficulty() == Word.Difficulty.HARD)
                                                        badgeClass = "bg-danger";
                                                        %>
                                                        <tr>
                                                            <td class="ps-4" style="color: var(--text-secondary);">#<%=
                                                                    word.getId() %>
                                                            </td>
                                                            <td
                                                                style="font-family: 'Courier New', monospace; font-weight: bold; font-size: 1.1rem; color: var(--text-primary);">
                                                                <%= word.getText() %>
                                                            </td>
                                                            <td><span class="badge <%= badgeClass %> px-3 py-2">
                                                                    <%= word.getDifficulty() %>
                                                                </span></td>
                                                            <td class="text-end pe-4">
                                                                <form
                                                                    action="${pageContext.request.contextPath}/admin/removeWord"
                                                                    method="post" style="display:inline;">
                                                                    <input type="hidden" name="id"
                                                                        value="<%= word.getId() %>">
                                                                    <button type="submit"
                                                                        class="btn btn-sm btn-outline-danger"
                                                                        style="border-color: var(--neon-pink); color: var(--neon-pink);">
                                                                        <i class="bi bi-trash"></i> DELETE
                                                                    </button>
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