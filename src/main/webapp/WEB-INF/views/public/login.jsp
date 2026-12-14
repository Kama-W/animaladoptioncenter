<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div class="card auth-card">
        <h2>Sign in</h2>
        <c:if test="${not empty error}">
            <div class="alert-error"><c:out value="${error}"/></div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/login">
            <label>Username</label>
            <input type="text" name="username" required autofocus>
            <label>Password</label>
            <input type="password" name="password" required>
            <button type="submit" class="btn-primary">Sign in</button>
        </form>
        <p class="muted" style="margin-top:16px">
            No account?
            <a href="${pageContext.request.contextPath}/register">Register here</a>.
        </p>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>