<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Animals looking for a home</h2>
    <p class="muted" style="margin-top:-8px;">
        <c:out value="${totalInCenter}"/> animals currently in the center.
    </p>

    <div class="grid-cards">
        <c:forEach var="a" items="${animals}">
            <div class="card animal-card">
                <div class="animal-thumb">
                    <c:choose>
                        <c:when test="${not empty a.imageUrl}">
                            <img src="${pageContext.request.contextPath}${a.imageUrl}" alt="${a.name}">
                        </c:when>
                        <c:otherwise>
                            <div class="thumb-placeholder">${a.species}</div>
                        </c:otherwise>
                    </c:choose>
                </div>
                <h3 style="margin:12px 0 4px;">${a.name}</h3>
                <p class="muted" style="margin:0 0 8px;">
                    ${a.species} &middot; ${a.gender}
                    <c:if test="${not empty a.ageMonths}"> &middot; <c:out value="${a.ageMonths}"/> mo</c:if>
                </p>
                <a class="btn-primary" href="${pageContext.request.contextPath}/animals/detail?id=${a.animalId}">View</a>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty animals}">
        <div class="card"><p class="muted">No animals available right now.</p></div>
    </c:if>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>