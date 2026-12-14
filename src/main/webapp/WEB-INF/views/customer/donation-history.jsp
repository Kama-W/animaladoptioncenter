<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div style="display:flex; justify-content:space-between; align-items:center;">
        <h2 style="margin:0;">My Donations</h2>
        <a class="btn-primary" href="${pageContext.request.contextPath}/donations">+ Donate again</a>
    </div>

    <c:if test="${not empty sessionScope.flash}">
        <div class="card" style="background:#E7F6EC; color:var(--success);
                                border-color:#CDEBD5; margin-top:16px;">
            <c:out value="${sessionScope.flash}"/>
        </div>
        <c:remove var="flash" scope="session"/>
    </c:if>

    <p class="muted" style="margin-top:8px;">
        <strong style="color:var(--orange-500); font-size:20px;">
            RM <fmt:formatNumber value="${totalDonated}" pattern="#,##0.00"/>
        </strong>
        total donated so far.
    </p>

    <c:if test="${empty donations}">
        <div class="card"><p class="muted" style="margin:0;">No donations yet.</p></div>
    </c:if>

    <c:if test="${not empty donations}">
        <div class="card" style="padding:0; overflow-x:auto;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Date</th><th>Amount (RM)</th>
                        <th>Target</th><th>Message</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${donations}">
                        <tr>
                            <td>${d.donationId}</td>
                            <td><fmt:formatDate value="${d.donatedAt}" pattern="dd MMM yyyy HH:mm"/></td>
                            <td><fmt:formatNumber value="${d.amount}" pattern="#,##0.00"/></td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty d.animalName}">${d.animalName}</c:when>
                                    <c:otherwise><span class="muted">General</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td><c:out value="${d.message}"/></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>