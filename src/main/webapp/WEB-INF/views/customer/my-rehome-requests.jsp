<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div style="display:flex; justify-content:space-between; align-items:center;">
        <h2 style="margin:0;">My Rehome Requests</h2>
        <a class="btn-primary" href="${pageContext.request.contextPath}/customer/rehome">+ New Request</a>
    </div>

    <c:if test="${empty requests}">
        <div class="card" style="margin-top:16px;">
            <p class="muted" style="margin:0;">You haven't submitted any rehome requests yet.</p>
        </div>
    </c:if>

    <c:if test="${not empty requests}">
        <div class="card" style="padding:0; overflow-x:auto; margin-top:16px;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Animal</th><th>Species</th>
                        <th>Submitted</th><th>Status</th><th>Linked Animal</th><th>Notes</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${requests}">
                        <tr>
                            <td>${r.requestId}</td>
                            <td>${r.name}</td>
                            <td>${r.species}</td>
                            <td><fmt:formatDate value="${r.createdAt}" pattern="dd MMM yyyy"/></td>
                            <td>
                                <span class="badge badge-${fn:toLowerCase(r.status)}">
                                    ${r.status}
                                </span>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty r.animalId}">Animal #${r.animalId}</c:when>
                                    <c:otherwise><span class="muted">—</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td><c:out value="${r.decisionNotes}"/></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>