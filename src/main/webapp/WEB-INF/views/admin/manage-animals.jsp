<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <div style="display:flex; justify-content:space-between; align-items:center;">
        <h2 style="margin:0;">Manage Animals</h2>
        <a class="btn-primary" href="${pageContext.request.contextPath}/admin/animals/form">+ Add Animal</a>
    </div>
    <p class="muted" style="margin-top:4px;">
        <c:out value="${totalInCenter}"/> animals currently in the center.
    </p>

    <div class="card" style="padding:0; overflow-x:auto;">
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th><th>Name</th><th>Species</th><th>Breed</th>
                    <th>Gender</th><th>Age (mo)</th><th>Status</th><th></th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="a" items="${animals}">
                    <tr>
                        <td>${a.animalId}</td>
                        <td>${a.name}</td>
                        <td>${a.species}</td>
                        <td>${a.breed}</td>
                        <td>${a.gender}</td>
                        <td><c:out value="${a.ageMonths}"/></td>
                        <td>
                            <span class="badge badge-${fn:toLowerCase(a.status)}">${a.status}</span>
                        </td>
                        <td style="text-align:right; white-space:nowrap;">
                            <a class="btn-outline" style="padding:6px 10px;" 
                               href="${pageContext.request.contextPath}/admin/animals/form?id=${a.animalId}">Edit</a>
                            <c:if test="${a.status != 'ARCHIVED'}">
                                <form method="post" style="display:inline;"
                                      action="${pageContext.request.contextPath}/admin/animals/archive"
                                      onsubmit="return confirm('Archive this animal?');">
                                    <input type="hidden" name="id" value="${a.animalId}">
                                    <button type="submit" class="btn-outline"
                                            style="padding:6px 10px; color:var(--danger); border-color:var(--danger);">
                                        Archive
                                    </button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>