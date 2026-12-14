<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Rehome Requests</h2>

    <div class="filter-bar">
        <a class="filter-chip ${empty filter ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/rehome">All</a>
        <a class="filter-chip ${filter == 'PENDING' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/rehome?status=PENDING">Pending</a>
        <a class="filter-chip ${filter == 'APPROVED' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/rehome?status=APPROVED">Approved</a>
        <a class="filter-chip ${filter == 'REJECTED' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/admin/rehome?status=REJECTED">Rejected</a>
    </div>

    <c:if test="${not empty error}">
        <div class="alert-error"><c:out value="${error}"/></div>
    </c:if>

    <c:if test="${empty requests}">
        <div class="card"><p class="muted" style="margin:0;">No requests found.</p></div>
    </c:if>

    <c:if test="${not empty requests}">
        <div class="card" style="padding:0; overflow-x:auto;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Customer</th><th>Animal</th><th>Species</th>
                        <th>Reason</th><th>Submitted</th><th>Status</th><th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${requests}">
                        <tr>
                            <td>${r.requestId}</td>
                            <td>${r.customerName}</td>
                            <td>${r.name}</td>
                            <td>${r.species}</td>
                            <td style="max-width:220px;">
                                <span class="muted"><c:out value="${r.reason}"/></span>
                            </td>
                            <td><fmt:formatDate value="${r.createdAt}" pattern="dd MMM yyyy"/></td>
                            <td>
                                <span class="badge badge-${fn:toLowerCase(r.status)}">
                                    ${r.status}
                                </span>
                            </td>
                            <td style="white-space:nowrap;">
                                <c:if test="${r.status == 'PENDING'}">
                                    <form method="post" style="display:inline;"
                                          action="${pageContext.request.contextPath}/admin/rehome/approve"
                                          onsubmit="return confirm('Approve this request? A new animal listing will be created.');">
                                        <input type="hidden" name="requestId" value="${r.requestId}">
                                        <input type="hidden" name="notes" value="Approved by staff.">
                                        <button type="submit" class="btn-primary" style="padding:6px 10px;">Approve</button>
                                    </form>
                                    <form method="post" style="display:inline;"
                                          action="${pageContext.request.contextPath}/admin/rehome/reject"
                                          onsubmit="return confirm('Reject this request?');">
                                        <input type="hidden" name="requestId" value="${r.requestId}">
                                        <input type="hidden" name="notes" value="Rejected by staff.">
                                        <button type="submit" class="btn-outline"
                                                style="padding:6px 10px; color:var(--danger); border-color:var(--danger);">
                                            Reject
                                        </button>
                                    </form>
                                </c:if>
                                <c:if test="${r.status == 'APPROVED' && not empty r.animalId}">
                                    <span class="muted">Created Animal #${r.animalId}</span>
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