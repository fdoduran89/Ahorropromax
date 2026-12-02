<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recuperar Contraseña</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background: #0B1E36; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .card { background: white; padding: 40px; border-radius: 12px; width: 100%; max-width: 400px; border-top: 6px solid #D4AF37; box-shadow: 0 10px 25px rgba(0,0,0,0.5); }
        h2 { color: #0B1E36; text-align: center; margin-top: 0; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; font-weight: bold; color: #0B1E36; }
        .form-control { width: 100%; padding: 12px; border: 1px solid #d1d5db; border-radius: 8px; box-sizing: border-box; }
        .btn-gold { width: 100%; padding: 12px; background: #0B1E36; color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: bold; cursor: pointer; }
        .alert-success { background: #d1fae5; color: #065f46; padding: 10px; border-radius: 8px; margin-bottom: 20px; text-align: center; }
        .alert-error { background: #fee2e2; color: #991b1b; padding: 10px; border-radius: 8px; margin-bottom: 20px; text-align: center; }
        .link { display: block; text-align: center; margin-top: 15px; color: #6b7280; text-decoration: none; font-size: 14px; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Recuperar Contraseña</h2>
        <c:if test="${not empty mensaje}"><div class="alert-success">${mensaje}</div></c:if>
        <c:if test="${not empty error}"><div class="alert-error">${error}</div></c:if>
        
        <form action="${pageContext.request.contextPath}/solicitar-recuperacion" method="post">
            <div class="form-group">
                <label>Ingrese su cédula</label>
                <input type="text" name="username" class="form-control" required placeholder="Ej: 900100100">
            </div>
            <button type="submit" class="btn-gold">Enviar enlace de recuperación</button>
        </form>
        
        <a href="${pageContext.request.contextPath}/login" class="link">Volver al inicio de sesión</a>
    </div>
</body>
</html>