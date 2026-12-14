<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Admin Dashboard</h2>

    <div class="stats-grid">
        <div class="card stat-card">
            <div class="stat-label">Total Animals in Center</div>
            <div class="stat-value"><c:out value="${totalInCenter}"/></div>
            <a class="btn-outline" style="margin-top:12px;"
               href="${pageContext.request.contextPath}/admin/animals">Manage</a>
        </div>

        <div class="card stat-card">
            <div class="stat-label">Adoptions (past week)</div>
            <div class="stat-value"><c:out value="${adoptionsWeek}"/></div>
            <p class="muted" style="margin:0;">Approved in last 7 days</p>
        </div>

        <div class="card stat-card">
            <div class="stat-label">Adoptions (past month)</div>
            <div class="stat-value"><c:out value="${adoptionsMonth}"/></div>
            <p class="muted" style="margin:0;">Approved in last 30 days</p>
        </div>

        <div class="card stat-card">
            <div class="stat-label">Applications Approved / Pending</div>
            <div class="stat-value">
                <c:out value="${appsApproved}"/> / <c:out value="${appsPending}"/>
            </div>
            <p class="muted" style="margin:0;">
                Approved total / pending (submitted + under review)
            </p>
        </div>

        <div class="card stat-card">
            <div class="stat-label">Total Donations</div>
            <div class="stat-value" style="font-size:26px;">
                RM <fmt:formatNumber value="${totalDonations}" pattern="#,##0.00"/>
            </div>
            <a class="btn-outline" style="margin-top:12px;"
               href="${pageContext.request.contextPath}/admin/donations">Report</a>
        </div>
    </div>

    <a class="btn-outline" style="margin-top:16px;"
       href="${pageContext.request.contextPath}/admin/applications">Review Applications</a>
    <a class="btn-outline" style="margin-top:16px; margin-left:8px;"
       href="${pageContext.request.contextPath}/admin/rehome">Review Rehome Requests</a>
    <a class="btn-outline" style="margin-top:16px; margin-left:8px;"
       href="${pageContext.request.contextPath}/admin/donations">Donation Report</a>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>