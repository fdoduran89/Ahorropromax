<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/includes/header.jsp" />

<div class="container">
    <h1 style="color: var(--bbc-navy); margin-top: 0;">Gestión de Asesores</h1>
    
    <c:if test="${not empty mensaje}">
        <div class="alert-success">${mensaje}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>

    <a href="${pageContext.request.contextPath}/asesor/nuevo" class="btn-gold" style="margin-bottom: 20px;">+ Registrar Nuevo Asesor</a>
    
    <table class="table">
        <thead>
            <tr>
                <th>Cédula</th>
                <th>Nombre Completo</th>
                <th>Salario Básico</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="ase" items="${asesores}">
                <tr>
                    <td>${ase.identificacion}</td>
                    <td>${ase.nombreCompleto}</td>
                    <td>$${ase.salarioBasico}</td>
                    <td>
                        <c:choose>
                            <c:when test="${ase.activo}">
                                <span style="color: green; font-weight: bold;">Activo</span>
                            </c:when>
                            <c:otherwise>
                                <span style="color: red; font-weight: bold;">Inactivo</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/asesor/cambiar-estado?id=${ase.id}" class="btn-gold" style="padding: 5px 10px; font-size: 12px; background: #f59e0b; color: white;">
                            Cambiar Estado
                        </a>
                        
                        <c:if test="${sessionScope.usuarioLogueado.rol == 'SUPERADMIN'}">
                            <a href="${pageContext.request.contextPath}/asesor/eliminar?id=${ase.id}" class="btn-gold" style="padding: 5px 10px; font-size: 12px; background: #dc2626; color: white;" onclick="return confirm('¿Está seguro de eliminar este asesor?');">
                                Eliminar
                            </a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<jsp:include page="/includes/footer.jsp" />