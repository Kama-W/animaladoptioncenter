<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>
<div class="container">
    <div class="card">
        <h1>500 — Something went wrong</h1>
        <p class="muted">The page you were looking for doesn't exist.</p>
        <a href="${pageContext.request.contextPath}/home" class="btn-outline">Back to Home</a>
    </div>
</div>
<%@ include file="/WEB-INF/views/layout/footer.jspf" %>