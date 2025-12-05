<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>RetroKey Admin Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.7.2/font/bootstrap-icons.css">
    </head>

    <body class="d-flex-center min-vh-100">
        <div class="login-card">
            <h2 class="brand-logo text-center mb-4" style="font-size: 2.5rem;">RETRO KEY +</h2>
            <h4 class="text-center mb-4"
                style="color: var(--text-secondary); font-family: 'Orbitron', sans-serif; letter-spacing: 2px;">
                SYSTEM ACCESS</h4>

            <% if (request.getAttribute("error") !=null) { %>
                <div class="alert alert-danger text-center" role="alert"
                    style="background: rgba(255,0,0,0.1); border: 1px solid #f00; color: #ff4444; backdrop-filter: blur(5px);">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                    <%= request.getAttribute("error") %>
                </div>
                <% } %>

                    <form action="${pageContext.request.contextPath}/admin/login" method="post">
                        <div class="mb-4">
                            <label for="username" class="form-label"
                                style="color: var(--neon-cyan); letter-spacing: 1px;">OPERATOR ID</label>
                            <input type="text" class="form-control form-control-lg" id="username" name="username"
                                placeholder="ENTER ID" required style="text-transform: uppercase;">
                        </div>
                        <div class="mb-4">
                            <label for="password" class="form-label"
                                style="color: var(--neon-cyan); letter-spacing: 1px;">ACCESS CODE</label>
                            <input type="password" class="form-control form-control-lg" id="password" name="password"
                                placeholder="ENTER CODE" required>
                        </div>
                        <div class="d-grid pt-3">
                            <button type="submit" class="btn btn-primary btn-lg py-3"
                                style="font-size: 1.2rem;">INITIALIZE SESSION</button>
                        </div>
                    </form>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>