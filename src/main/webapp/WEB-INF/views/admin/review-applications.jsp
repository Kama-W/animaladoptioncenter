<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Adoption Applications</h2>

    <div class="filter-bar">
        <a class="filter-chip ${empty filter ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/applications">All</a>
        <a class="filter-chip ${filter == 'SUBMITTED' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/applications?status=SUBMITTED">Submitted</a>
        <a class="filter-chip ${filter == 'UNDER_REVIEW' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/applications?status=UNDER_REVIEW">Under Review</a>
        <a class="filter-chip ${filter == 'APPROVED' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/applications?status=APPROVED">Approved</a>
        <a class="filter-chip ${filter == 'REJECTED' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/applications?status=REJECTED">Rejected</a>
    </div>

    <c:if test="${not empty error}">
        <div class="alert-error"><c:out value="${error}"/></div>
    </c:if>

    <c:if test="${empty applications}">
        <div class="card"><p class="muted" style="margin:0;">No applications found.</p></div>
    </c:if>

    <c:if test="${not empty applications}">
        <div class="card" style="padding:0; overflow-x:auto;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Customer</th><th>Animal</th>
                        <th>Message</th><th>Submitted</th><th>Status</th><th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="app" items="${applications}">
                        <tr>
                            <td>${app.applicationId}</td>
                            <td>${app.customerName}</td>
                            <td>${app.animalName}</td>
                            <td style="max-width:220px;">
                                <span class="muted"><c:out value="${app.message}"/></span>
                            </td>
                            <td><fmt:formatDate value="${app.createdAt}" pattern="dd MMM yyyy"/></td>
                            <td>
                                <span class="badge badge-${fn:toLowerCase(app.status)}">
                                    ${app.status}
                                </span>
                            </td>
                            <td style="white-space:nowrap;">
                                <c:if test="${app.status == 'SUBMITTED' || app.status == 'UNDER_REVIEW'}">
                                    <form method="post" style="display:inline;"
                                          action="${pageContext.request.contextPath}/admin/applications/approve"
                                          onsubmit="return confirm('Approve this application? The animal will be marked ADOPTED.');">
                                        <input type="hidden" name="applicationId" value="${app.applicationId}">
                                        <input type="hidden" name="notes" value="Approved by staff.">
                                        <button type="submit" class="btn-primary" style="padding:6px 10px;">Approve</button>
                                    </form>
                                    <form method="post" style="display:inline;"
                                          action="${pageContext.request.contextPath}/admin/applications/reject"
                                          onsubmit="return confirm('Reject this application?');">
                                        <input type="hidden" name="applicationId" value="${app.applicationId}">
                                        <input type="hidden" name="notes" value="Rejected by staff.">
                                        <button type="submit" class="btn-outline"
                                                style="padding:6px 10px; color:var(--danger); border-color:var(--danger);">
                                            Reject
                                        </button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>