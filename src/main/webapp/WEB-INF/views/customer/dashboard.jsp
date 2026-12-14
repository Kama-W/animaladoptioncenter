<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Welcome, <c:out value="${sessionScope.currentUser.username}"/></h2>

    <a class="btn-outline" style="margin-bottom:16px;"
       href="${pageContext.request.contextPath}/customer/applications">My Applications</a>
    <a class="btn-outline" style="margin-left:8px; margin-bottom:16px;"
       href="${pageContext.request.contextPath}/customer/rehome/list">My Rehome Requests</a>
    <a class="btn-outline" style="margin-left:8px; margin-bottom:16px;"
       href="${pageContext.request.contextPath}/customer/donations">My Donations</a>

    <div class="stats-grid">
        <div class="card stat-card">
            <div class="stat-label">Animals currently in the center</div>
            <div class="stat-value"><c:out value="${totalInCenter}"/></div>
            <a class="btn-primary" style="margin-top:12px;"
               href="${pageContext.request.contextPath}/animals">Browse</a>
        </div>

        <div class="card stat-card">
            <div class="stat-label">My Applications</div>
            <div class="stat-value"><c:out value="${myApplications}"/></div>
            <a class="btn-outline" style="margin-top:12px;"
               href="${pageContext.request.contextPath}/customer/applications">View all</a>
        </div>

        <div class="card stat-card">
            <div class="stat-label">My Donations</div>
            <div class="stat-value" style="font-size:24px;">
                RM <fmt:formatNumber value="${myDonationsTotal}" pattern="#,##0.00"/>
            </div>
            <a class="btn-outline" style="margin-top:12px;"
               href="${pageContext.request.contextPath}/customer/donations">History</a>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>