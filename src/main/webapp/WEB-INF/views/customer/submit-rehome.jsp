<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<div class="container">
    <h2>Submit a Rehome Request</h2>
    <p class="muted" style="margin-top:-8px;">
        Tell us about the animal you'd like to surrender to our center.
        Our staff will review and contact you.
    </p>

    <c:if test="${not empty error}">
        <div class="alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form class="card" method="post" enctype="multipart/form-data"
          action="${pageContext.request.contextPath}/customer/rehome/submit">

        <label>Animal name *</label>
        <input type="text" name="name" required value="${param.name}">

        <div style="display:grid; grid-template-columns:1fr 1fr; gap:16px;">
            <div>
                <label>Species *</label>
                <select name="species" required>
                    <option value="CAT">CAT</option>
                    <option value="DOG">DOG</option>
                    <option value="RABBIT">RABBIT</option>
                    <option value="BIRD">BIRD</option>
                    <option value="OTHER">OTHER</option>
                </select>
            </div>
            <div>
                <label>Breed</label>
                <input type="text" name="breed" value="${param.breed}">
            </div>
            <div>
                <label>Gender *</label>
                <select name="gender" required>
                    <option value="MALE">MALE</option>
                    <option value="FEMALE">FEMALE</option>
                    <option value="UNKNOWN">UNKNOWN</option>
                </select>
            </div>
            <div>
                <label>Age (months)</label>
                <input type="number" name="ageMonths" min="0" value="${param.ageMonths}">
            </div>
            <div>
                <label>Color</label>
                <input type="text" name="color" value="${param.color}">
            </div>
        </div>

        <label>Photo (optional)</label>
        <input type="file" name="image" accept="image/*">

        <label>Description</label>
        <textarea name="description" rows="3"
                  placeholder="Temperament, habits, medical history...">${param.description}</textarea>

        <label>Reason for rehoming *</label>
        <textarea name="reason" rows="3" required
                  placeholder="e.g. moving overseas, allergies, cannot afford care.">${param.reason}</textarea>

        <div style="margin-top:16px;">
            <button type="submit" class="btn-primary">Submit Request</button>
            <a class="btn-outline" style="margin-left:8px;"
               href="${pageContext.request.contextPath}/customer/dashboard">Cancel</a>
        </div>
    </form>
</div>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>