<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>${empty animal ? 'Add Animal' : 'Edit Animal'}</h2>
    <c:if test="${not empty error}">
        <div class="alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form class="card" method="post" enctype="multipart/form-data"
          action="${pageContext.request.contextPath}/admin/animals/save">
        <c:if test="${not empty animal}">
            <input type="hidden" name="animalId" value="${animal.animalId}">
            <input type="hidden" name="existingImageUrl" value="${animal.imageUrl}">
        </c:if>

        <label>Name *</label>
        <input type="text" name="name" required value="${animal.name}">

        <div style="display:grid; grid-template-columns:1fr 1fr; gap:16px;">
            <div>
                <label>Species *</label>
                <select name="species" required>
                    <c:forEach var="s" items="CAT,DOG,RABBIT,BIRD,OTHER">
                        <option value="${s}" ${animal.species.name() == s ? 'selected' : ''}>${s}</option>
                    </c:forEach>
                </select>
            </div>
            <div>
                <label>Breed</label>
                <input type="text" name="breed" value="${animal.breed}">
            </div>
            <div>
                <label>Gender *</label>
                <select name="gender" required>
                    <c:forEach var="g" items="MALE,FEMALE,UNKNOWN">
                        <option value="${g}" ${animal.gender.name() == g ? 'selected' : ''}>${g}</option>
                    </c:forEach>
                </select>
            </div>
            <div>
                <label>Age (months)</label>
                <input type="number" name="ageMonths" min="0" value="${animal.ageMonths}">
            </div>
            <div>
                <label>Color</label>
                <input type="text" name="color" value="${animal.color}">
            </div>
            <div>
                <label>Status *</label>
                <select name="status" required>
                    <c:forEach var="st" items="AVAILABLE,PENDING,ADOPTED,ARCHIVED">
                        <option value="${st}" ${animal.status.name() == st ? 'selected' : ''}>${st}</option>
                    </c:forEach>
                </select>
            </div>
        </div>

        <label>Photo</label>
        <c:if test="${not empty animal.imageUrl}">
            <div style="margin-bottom:8px;">
                <img src="${pageContext.request.contextPath}${animal.imageUrl}" ...>
                     alt="${animal.name}"
                     style="max-width:160px; max-height:160px; border-radius:6px;
                            border:1px solid var(--border-light);">
                <p class="muted" style="margin:4px 0 0;">
                    Current image. Upload a new one to replace it.
                </p>
            </div>
        </c:if>
        <input type="file" name="image" accept="image/*">

        <label>Description</label>
        <textarea name="description" rows="4">${animal.description}</textarea>

        <div style="margin-top:16px;">
            <button type="submit" class="btn-primary">Save</button>
            <a class="btn-outline" style="margin-left:8px;"
               href="${pageContext.request.contextPath}/admin/animals">Cancel</a>
        </div>
    </form>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>