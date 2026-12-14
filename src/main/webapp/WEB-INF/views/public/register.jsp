<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div class="card auth-card">
        <h2>Create a customer account</h2>
        <c:if test="${not empty error}">
            <div class="alert-error"><c:out value="${error}"/></div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/register">
            <label>Username</label>
            <input type="text" name="username" required>
            <label>Email</label>
            <input type="email" name="email" required>
            <label>Password (min 6)</label>
            <input type="password" name="password" required>
            <label>Full name</label>
            <input type="text" name="fullName" required>
            <label>Phone</label>
            <input type="text" name="phone">
            <label>Address</label>
            <input type="text" name="address">
            <button type="submit" class="btn-primary">Register</button>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>