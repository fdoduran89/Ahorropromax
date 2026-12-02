<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
    if (session.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<jsp:include page="/includes/header.jsp" />

<div class="container">
    <h1 style="color: var(--bbc-navy); margin-top: 0;">Bienvenido a Ahorro Promax</h1>
    <p>Sistema de gestión de créditos de libranza corporativa para el Banco BBC.</p>
    
    <div class="menu-grid">
        
        <c:if test="${sessionScope.usuarioLogueado.rol == 'DIRECTOR' || sessionScope.usuarioLogueado.rol == 'SUPERADMIN'}">
            <a href="${pageContext.request.contextPath}/empresa/listar" class="menu-card">
                <h3>Empresas</h3>
                <p>Clientes corporativos</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/empleado/listar" class="menu-card">
                <h3>Empleados</h3>
                <p>Gestión de personal</p>
            </a>

            <a href="${pageContext.request.contextPath}/asesor/listar" class="menu-card">
                <h3>Asesores</h3>
                <p>Gestión de usuarios</p>
            </a>
        </c:if>

        <a href="${pageContext.request.contextPath}/empleado/carga-masiva" class="menu-card">
            <h3>Carga Masiva</h3>
            <p>Subir archivo Excel</p>
        </a>

        <a href="${pageContext.request.contextPath}/credito/registrar" class="menu-card">
            <h3>Créditos</h3>
            <p>Simulación y amortización</p>
        </a>

        <c:if test="${sessionScope.usuarioLogueado.rol == 'DIRECTOR' || sessionScope.usuarioLogueado.rol == 'SUPERADMIN'}">
            <a href="${pageContext.request.contextPath}/prueba-conexion" class="menu-card">
                <h3>Prueba BD</h3>
                <p>Verificar MySQL</p>
            </a>
        </c:if>

    </div>
</div>

<jsp:include page="/includes/footer.jsp" />