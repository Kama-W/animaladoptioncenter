<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>My Adoption Applications</h2>

    <c:if test="${empty applications}">
        <div class="card">
            <p class="muted" style="margin:0;">
                You haven't applied for any animals yet.
                <a href="${pageContext.request.contextPath}/animals">Browse animals</a>
            </p>
        </div>
    </c:if>

    <c:if test="${not empty applications}">
        <div class="card" style="padding:0; overflow-x:auto;">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th><th>Animal</th><th>Submitted</th>
                        <th>Status</th><th>Reviewed</th><th>Notes</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="app" items="${applications}">
                        <tr>
                            <td>${app.applicationId}</td>
                            <td>${app.animalName}</td>
                            <td><fmt:formatDate value="${app.createdAt}" pattern="dd MMM yyyy HH:mm"/></td>
                            <td>
                                <span class="badge badge-${fn:toLowerCase(app.status)}">
                                    ${app.status}
                                </span>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty app.reviewedAt}">
                                        <fmt:formatDate value="${app.reviewedAt}" pattern="dd MMM yyyy"/>
                                    </c:when>
                                    <c:otherwise><span class="muted">—</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td><c:out value="${app.decisionNotes}"/></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>