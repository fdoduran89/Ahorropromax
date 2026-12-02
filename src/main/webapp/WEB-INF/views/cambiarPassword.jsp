<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/includes/header.jsp" />

<div class="container">
    <h1 style="color: var(--bbc-navy); margin-top: 0;">Cambiar Contraseña</h1>
    <p>Actualice su clave de acceso al sistema.</p>
    
    <c:if test="${not empty mensaje}">
        <div class="alert-success">${mensaje}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>
    
    <form action="${pageContext.request.contextPath}/cambiar-password" method="post">
        <div class="form-group">
            <label>Contraseña Actual</label>
            <input type="password" name="actual" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Nueva Contraseña</label>
            <input type="password" name="nueva" class="form-control" required>
        </div>
        <div style="margin-top: 20px;">
            <button type="submit" class="btn-gold">Actualizar Contraseña</button>
            <a href="${pageContext.request.contextPath}/" style="margin-left: 15px; color: #6b7280; text-decoration: none;">Cancelar</a>
        </div>
    </form>
</div>

<jsp:include page="/includes/footer.jsp" />