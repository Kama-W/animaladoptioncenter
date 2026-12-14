<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Support our animals</h2>
    <p class="muted" style="margin-top:-8px;">
        Your donation helps us provide food, shelter, and medical care.
        You can donate generally to the center or target a specific animal.
    </p>

    <c:if test="${not empty error}">
        <div class="alert-error"><c:out value="${error}"/></div>
    </c:if>

    <c:choose>
        <c:when test="${empty sessionScope.currentUser || sessionScope.currentUser.role != 'CUSTOMER'}">
            <div class="card">
                <p class="muted" style="margin:0 0 12px;">
                    Please log in as a customer to make a donation.
                </p>
                <a class="btn-primary" href="${pageContext.request.contextPath}/login">Log in</a>
                <a class="btn-outline" style="margin-left:8px;"
                   href="${pageContext.request.contextPath}/register">Register</a>
            </div>
        </c:when>
        <c:otherwise>
            <form class="card auth-card" method="post"
                  action="${pageContext.request.contextPath}/donations"
                  style="max-width:520px;">

                <label>Amount (RM) *</label>
                <input type="number" name="amount" step="0.01" min="1" required
                       placeholder="e.g. 50.00">

                <label>Donate to</label>
                <select name="animalId">
                    <option value="">General donation (to the center)</option>
                    <c:forEach var="a" items="${animals}">
                        <option value="${a.animalId}"
                            ${selectedAnimalId == a.animalId ? 'selected' : ''}>
                            ${a.name} (${a.species})
                        </option>
                    </c:forEach>
                </select>

                <label>Message (optional)</label>
                <textarea name="message" rows="3"
                          placeholder="A short message we can show with your donation."></textarea>

                <div style="margin-top:16px;">
                    <button type="submit" class="btn-primary">Donate</button>
                    <a class="btn-outline" style="margin-left:8px;"
                       href="${pageContext.request.contextPath}/home">Cancel</a>
                </div>
            </form>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>