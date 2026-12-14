<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Donation Report</h2>

    <div class="stats-grid">
        <div class="card stat-card">
            <div class="stat-label">Total Donations</div>
            <div class="stat-value">
                RM <fmt:formatNumber value="${totalAll}" pattern="#,##0.00"/>
            </div>
        </div>
    </div>

    <c:if test="${empty donations}">
        <div class="card" style="margin-top:16px;">
            <p class="muted" style="margin:0;">No donations yet.</p>
        </div>
    </c:if>

    <c:if test="${not empty donations}">
        <div class="card" style="padding:0; overflow-x:auto; margin-top:16px;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Date</th><th>Donor</th>
                        <th>Amount (RM)</th><th>Target</th><th>Message</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${donations}">
                        <tr>
                            <td>${d.donationId}</td>
                            <td><fmt:formatDate value="${d.donatedAt}" pattern="dd MMM yyyy HH:mm"/></td>
                            <td>${d.customerName}</td>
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