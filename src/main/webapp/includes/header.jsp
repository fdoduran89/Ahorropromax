<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Ahorro Promax - Banco BBC</title>
    <style>
        :root {
            --bbc-navy: #0B1E36;
            --bbc-gold: #D4AF37;
        }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f3f4f6; margin: 0; padding: 0; }
        .bbc-header { background-color: var(--bbc-navy); color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .bbc-header .logo { font-size: 24px; font-weight: 800; color: var(--bbc-gold); }
        .bbc-header .nav-links { display: flex; align-items: center; flex-wrap: wrap; }
        .bbc-header .nav-links a { color: white; text-decoration: none; margin-left: 20px; font-weight: 500; font-size: 14px; transition: color 0.2s; }
        .bbc-header .nav-links a:hover { color: var(--bbc-gold); }
        .container { max-width: 1000px; margin: 40px auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }
        .btn-gold { background-color: var(--bbc-gold); color: var(--bbc-navy); padding: 10px 20px; border-radius: 6px; text-decoration: none; font-weight: bold; display: inline-block; transition: background 0.3s; border: none; cursor: pointer; }
        .btn-gold:hover { background-color: #B8972E; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; font-weight: bold; color: var(--bbc-navy); }
        .form-control { width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; box-sizing: border-box; }
        .form-control:focus { outline: none; border-color: var(--bbc-gold); box-shadow: 0 0 0 2px rgba(212, 175, 55, 0.2); }
        .alert-success { background-color: #d1fae5; color: #065f46; padding: 15px; border-radius: 6px; margin-bottom: 20px; }
        .alert-error { background-color: #fee2e2; color: #991b1b; padding: 15px; border-radius: 6px; margin-bottom: 20px; }
        
        .menu-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 20px; margin-top: 30px; }
        .menu-card { padding: 20px; background: var(--bbc-navy); color: white; border-radius: 8px; text-align: center; border-bottom: 4px solid var(--bbc-gold); transition: transform 0.2s; text-decoration: none; display: block; }
        .menu-card:hover { transform: translateY(-5px); }
        .menu-card h3 { color: var(--bbc-gold); margin: 0 0 5px 0; }
        .menu-card p { margin: 0; font-size: 13px; color: #d1d5db; }
        
        .table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        .table th { background: var(--bbc-navy); color: white; padding: 10px; text-align: left; }
        .table td { padding: 10px; border-bottom: 1px solid #e5e7eb; }
    </style>
</head>
<body>
    <header class="bbc-header">
        <div class="logo">BANCO BBC</div>
        
        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/">Inicio</a>

            <c:if test="${sessionScope.usuarioLogueado.rol == 'DIRECTOR' || sessionScope.usuarioLogueado.rol == 'SUPERADMIN'}">
                <a href="${pageContext.request.contextPath}/empresa/listar">Empresas</a>
                <a href="${pageContext.request.contextPath}/empleado/listar">Empleados</a>
                <a href="${pageContext.request.contextPath}/asesor/listar">Asesores</a>
            </c:if>

            <a href="${pageContext.request.contextPath}/empleado/carga-masiva">Carga Masiva</a>
            <a href="${pageContext.request.contextPath}/credito/registrar">Créditos</a>
            
            <c:if test="${not empty sessionScope.usuarioLogueado}">
                <span style="color: var(--bbc-gold); margin-left: 20px; font-weight: bold; font-size: 12px;">
                    ${sessionScope.usuarioLogueado.rol} - ${sessionScope.usuarioLogueado.username}
                </span>
                <a href="${pageContext.request.contextPath}/cambiar-password" style="color: #93c5fd; margin-left: 15px;">Cambiar Clave</a>
                <a href="${pageContext.request.contextPath}/logout" style="color: #ff6b6b; margin-left: 15px; font-weight: bold;">Cerrar Sesión</a>
            </c:if>
        </nav>
    </header>