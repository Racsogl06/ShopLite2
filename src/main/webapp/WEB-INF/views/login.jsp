
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - ShopLite</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container py-5">
<h2>ShopLite - Login</h2>
<form method="post" action="login" class="mt-3 col-4">
    <div class="mb-3">
        <label class="form-label">Usuario</label>
        <input class="form-control" name="username" required>
    </div>
    <div class="mb-3">
        <label class="form-label">Contraseña</label>
        <input class="form-control" type="password" name="password" required>
    </div>
    <button class="btn btn-primary">Ingresar</button>
    <div class="text-danger mt-2">${error}</div>
</form>
</body>
</html>
