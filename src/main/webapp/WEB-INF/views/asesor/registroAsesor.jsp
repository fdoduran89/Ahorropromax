<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="/includes/header.jsp" />
<div class="container">
    <h1>Registrar Nuevo Asesor</h1>
    <c:if test="${not empty error}"><div class="alert-error">${error}</div></c:if>
    
    <form action="${pageContext.request.contextPath}/asesor/registrar" method="post">
        <div class="form-group"><label>Cédula</label><input type="text" name="identificacion" class="form-control" required></div>
        <div class="form-group"><label>Nombres</label><input type="text" name="nombres" class="form-control" required></div>
        <div class="form-group"><label>Apellidos</label><input type="text" name="apellidos" class="form-control" required></div>
        <div class="form-group"><label>Salario Básico</label><input type="number" name="salarioBasico" class="form-control" required></div>
        <div class="form-group"><label>Contraseña Inicial</label><input type="password" name="password" class="form-control" required></div>
        <button type="submit" class="btn-gold">Registrar Asesor</button>
    </form>
</div>
<jsp:include page="/includes/footer.jsp" />