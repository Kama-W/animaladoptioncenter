<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/layout/header.jspf" %>
<%@ include file="/WEB-INF/views/layout/navbar.jspf" %>

<%-- HERO --%>
<section class="hero">
    <div class="hero-inner hero-split">
        <div class="hero-text">
            <span class="hero-eyebrow">Animal Adoption Center</span>
            <h1 class="hero-title">Give a rescue animal<br>a second chance.</h1>
            <p class="hero-sub">
                <strong><c:out value="${totalInCenter}"/></strong>
                animals are currently in our center waiting for a loving home.
            </p>
            <div class="hero-actions">
                <a class="btn-primary btn-lg" href="${pageContext.request.contextPath}/animals">Meet the animals</a>
                <a class="btn-outline btn-lg" href="${pageContext.request.contextPath}/donations">Support the center</a>
            </div>
        </div>

        <c:if test="${not empty featuredAnimal}">
            <a class="hero-photo"
               href="${pageContext.request.contextPath}/animals/detail?id=${featuredAnimal.animalId}"
               title="Meet ${featuredAnimal.name}">
                <img src="${pageContext.request.contextPath}${featuredAnimal.imageUrl}"
                     alt="${featuredAnimal.name}">
                <span class="hero-photo-caption">
                    Meet <strong>${featuredAnimal.name}</strong> &middot; ${featuredAnimal.species}
                </span>
            </a>
        </c:if>
    </div>
</section>

<%-- HOW IT WORKS --%>
<section class="container">
    <div class="section-head">
        <h2>How adoption works</h2>
        <p class="muted">Three simple steps from meeting to bringing them home.</p>
    </div>

    <div class="steps-grid">
        <div class="card step-card">
            <div class="step-num">1</div>
            <h3>Browse</h3>
            <p class="muted">
                Find a cat, dog, rabbit or bird that matches your home and lifestyle.
            </p>
        </div>
        <div class="card step-card">
            <div class="step-num">2</div>
            <h3>Apply</h3>
            <p class="muted">
                Create an account and submit an adoption application for your chosen animal.
            </p>
        </div>
        <div class="card step-card">
            <div class="step-num">3</div>
            <h3>Welcome home</h3>
            <p class="muted">
                Our staff review your application and arrange a pick-up when approved.
            </p>
        </div>
    </div>
</section>

<%-- WHAT YOU CAN DO --%>
<section class="container">
    <div class="section-head">
        <h2>Ways to help</h2>
        <p class="muted">Not ready to adopt? There are other ways to make a difference.</p>
    </div>

    <div class="ways-grid">
        <a class="card way-card" href="${pageContext.request.contextPath}/donations">
            <div class="way-icon">RM</div>
            <h3>Donate</h3>
            <p class="muted">
                Fund food, shelter and medical care — for the whole center or a specific animal.
            </p>
            <span class="way-link">Make a donation &rarr;</span>
        </a>
        <c:choose>
            <c:when test="${not empty sessionScope.currentUser && sessionScope.currentUser.role == 'CUSTOMER'}">
                <a class="card way-card" href="${pageContext.request.contextPath}/customer/rehome">
                    <div class="way-icon">&#8962;</div>
                    <h3>Rehome</h3>
                    <p class="muted">
                        Can't keep a pet? Submit a rehome request and our staff will help.
                    </p>
                    <span class="way-link">Submit a request &rarr;</span>
                </a>
            </c:when>
            <c:otherwise>
                <a class="card way-card" href="${pageContext.request.contextPath}/register">
                    <div class="way-icon">&#8962;</div>
                    <h3>Rehome</h3>
                    <p class="muted">
                        Can't keep a pet? Register as a member to submit a rehome request.
                    </p>
                    <span class="way-link">Join the center &rarr;</span>
                </a>
            </c:otherwise>
        </c:choose>
        <a class="card way-card" href="${pageContext.request.contextPath}/animals">
            <div class="way-icon">&#9825;</div>
            <h3>Adopt</h3>
            <p class="muted">
                Give one of our residents a permanent, loving home.
            </p>
            <span class="way-link">See who's waiting &rarr;</span>
        </a>
    </div>
</section>

<%-- CLOSING BANNER --%>
<section class="container">
    <div class="cta-banner">
        <div>
            <h2 style="margin:0 0 4px;">Ready to meet your new best friend?</h2>
            <p class="muted" style="margin:0;">
                Browse our animals today — adoption applications take only a few minutes.
            </p>
        </div>
        <a class="btn-primary btn-lg" href="${pageContext.request.contextPath}/animals">Browse animals</a>
    </div>
</section>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>