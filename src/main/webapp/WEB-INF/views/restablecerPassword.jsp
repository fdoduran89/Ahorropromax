<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nueva Contraseña</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background: #0B1E36; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .card { background: white; padding: 40px; border-radius: 12px; width: 100%; max-width: 400px; border-top: 6px solid #D4AF37; box-shadow: 0 10px 25px rgba(0,0,0,0.5); }
        h2 { color: #0B1E36; text-align: center; margin-top: 0; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; font-weight: bold; color: #0B1E36; }
        .form-control { width: 100%; padding: 12px; border: 1px solid #d1d5db; border-radius: 8px; box-sizing: border-box; }
        .btn-gold { width: 100%; padding: 12px; background: #0B1E36; color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: bold; cursor: pointer; }
        .alert-error { background: #fee2e2; color: #991b1b; padding: 10px; border-radius: 8px; margin-bottom: 20px; text-align: center; }
        .link { display: block; text-align: center; margin-top: 15px; color: #6b7280; text-decoration: none; font-size: 14px; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Nueva Contraseña</h2>
        <c:if test="${not empty error}"><div class="alert-error">${error}</div></c:if>
        
        <form action="${pageContext.request.contextPath}/restablecer-password" method="post">
            <input type="hidden" name="token" value="${token}">
            <div class="form-group">
                <label>Nueva Contraseña</label>
                <input type="password" name="nuevaPassword" class="form-control" required placeholder="Mínimo 6 caracteres">
            </div>
            <button type="submit" class="btn-gold">Cambiar Contraseña</button>
        </form>
        
        <a href="${pageContext.request.contextPath}/login" class="link">Volver al inicio de sesión</a>
    </div>
</body>
</html>