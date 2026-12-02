<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Iniciar Sesión - Banco BBC</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        :root {
            --bbc-navy: #0B1E36;
            --bbc-gold: #D4AF37;
        }
        body { 
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
            background-color: var(--bbc-navy); 
            display: flex; 
            justify-content: center; 
            align-items: center; 
            height: 100vh; 
            margin: 0;
        }
        .login-card {
            background: white;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.5);
            width: 100%;
            max-width: 400px;
            border-top: 6px solid var(--bbc-gold);
        }
        .logo { text-align: center; margin-bottom: 30px; }
        .logo h1 { color: var(--bbc-navy); font-size: 28px; font-weight: 800; margin: 0; }
        .logo p { color: #6b7280; font-size: 14px; margin-top: 5px; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; font-weight: bold; color: var(--bbc-navy); }
        .form-control {
            width: 100%; padding: 12px; border: 1px solid #d1d5db; border-radius: 8px;
            box-sizing: border-box; font-size: 14px; transition: border 0.3s;
        }
        .form-control:focus { outline: none; border-color: var(--bbc-gold); box-shadow: 0 0 0 3px rgba(212, 175, 55, 0.2); }
        .btn-login {
            width: 100%; padding: 12px; background-color: var(--bbc-navy); color: white;
            border: none; border-radius: 8px; font-size: 16px; font-weight: bold;
            cursor: pointer; transition: background 0.3s;
        }
        .btn-login:hover { background-color: #142C4F; }
        .alert-error {
            background-color: #fee2e2; color: #991b1b; padding: 12px;
            border-radius: 8px; margin-bottom: 20px; font-size: 14px; text-align: center;
        }
    </style>
</head>
<body>
    <div class="login-card">
        <div class="logo">
            <h1>BANCO BBC</h1>
            <p>Portal de Libranzas Corporativas</p>
        </div>

        <c:if test="${not empty error}">
            <div class="alert-error">${error}</div>
        </c:if>

            <form action="${pageContext.request.contextPath}/login" method="post">
                <div class="form-group">
                    <label for="username">Cédula / Usuario</label>
                    <input type="text" id="username" name="username" class="form-control" required autofocus placeholder="Ingrese su número de cédula">
                </div>

                <div class="form-group">
                    <label for="password">Contraseña</label>
                    <input type="password" id="password" name="password" class="form-control" required placeholder="••••••••">
                </div>

                <button type="submit" class="btn-login">Ingresar al Sistema</button>
            </form>

            <br>
            <a href="${pageContext.request.contextPath}/solicitar-recuperacion" style="display: block; text-align: center; color: #6b7280; text-decoration: none; font-size: 14px;">
                ¿Olvidó su contraseña?
            </a>
    </div>
</body>
</html>