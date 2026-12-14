<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <a href="${pageContext.request.contextPath}/animals" class="muted">&larr; Back to list</a>

    <div class="card" style="margin-top:16px; display:flex; gap:24px; flex-wrap:wrap;">
        <div style="flex:1; min-width:260px;">
            <div class="animal-thumb" style="aspect-ratio:1/1;">
                <c:choose>
                    <c:when test="${not empty animal.imageUrl}">
                        <img src="${pageContext.request.contextPath}${animal.imageUrl}" alt="${animal.name}">
                    </c:when>
                    <c:otherwise>
                        <div class="thumb-placeholder">${animal.species}</div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
        <div style="flex:2; min-width:280px;">
            <h1 style="margin:0 0 8px;">${animal.name}</h1>
            <p class="muted" style="margin:0 0 16px;">
                ${animal.species} &middot; ${animal.breed} &middot; ${animal.gender}
                <c:if test="${not empty animal.ageMonths}">
                    &middot; <c:out value="${animal.ageMonths}"/> months
                </c:if>
            </p>
            <p><strong>Color:</strong> ${animal.color}</p>
            <p><strong>Status:</strong> ${animal.status}</p>
            <p style="white-space:pre-wrap;">${animal.description}</p>

            <c:choose>
                <c:when test="${sessionScope.currentUser.role == 'CUSTOMER' && animal.status == 'AVAILABLE'}">
                    <a class="btn-primary" href="${pageContext.request.contextPath}/customer/apply?animalId=${animal.animalId}">
                        Apply to Adopt
                    </a>
                </c:when>
                <c:when test="${empty sessionScope.currentUser}">
                    <a class="btn-primary" href="${pageContext.request.contextPath}/login">Log in to adopt</a>
                </c:when>
            </c:choose>

            <c:if test="${not empty sessionScope.currentUser && sessionScope.currentUser.role == 'CUSTOMER'}">
                <a class="btn-outline" style="margin-top:8px;"
                   href="${pageContext.request.contextPath}/donations?animalId=${animal.animalId}">
                    Donate to ${animal.name}
                </a>
            </c:if>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>