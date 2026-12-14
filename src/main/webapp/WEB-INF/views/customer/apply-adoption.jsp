<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div class="card auth-card" style="max-width:560px;">
        <h2 style="margin-top:0;">Apply to adopt ${animal.name}</h2>
        <p class="muted" style="margin-top:-4px;">
            ${animal.species} &middot; ${animal.breed} &middot; ${animal.gender}
        </p>

        <c:if test="${not empty error}">
            <div class="alert-error"><c:out value="${error}"/></div>
        </c:if>

        <form method="post"
              action="${pageContext.request.contextPath}/customer/apply/submit">
            <input type="hidden" name="animalId" value="${animal.animalId}">

            <label>Why do you want to adopt ${animal.name}?</label>
            <textarea name="message" rows="5"
                      placeholder="Tell us about your home, experience with pets, etc."></textarea>

            <div style="margin-top:16px;">
                <button type="submit" class="btn-primary">Submit Application</button>
                <a class="btn-outline" style="margin-left:8px;"
                   href="${pageContext.request.contextPath}/animals">Cancel</a>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>