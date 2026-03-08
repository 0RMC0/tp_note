<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<nav class="navbar">
    <div class="navbar-container">
        <a href="${pageContext.request.contextPath}/" class="navbar-brand">
            <span class="brand-mark"><i class="fas fa-layer-group"></i></span>
            <span class="brand-copy">
                <strong>NoteLab</strong>
                <small>Console académique</small>
            </span>
        </a>

        <div class="sidebar-section-title">Navigation</div>

        <div class="navbar-nav">
            <a href="${pageContext.request.contextPath}/notes" class="nav-link">
                <i class="fas fa-chart-line"></i>
                <span>Notes Finales</span>
            </a>
            <a href="${pageContext.request.contextPath}/admin/matieres" class="nav-link admin">
                <i class="fas fa-book"></i>
                <span>Matières</span>
            </a>
            <a href="${pageContext.request.contextPath}/admin/parametres" class="nav-link admin">
                <i class="fas fa-sliders-h"></i>
                <span>Paramètres</span>
            </a>
            <a href="${pageContext.request.contextPath}/admin/resolutions" class="nav-link admin">
                <i class="fas fa-cubes"></i>
                <span>Résolutions</span>
            </a>
            <a href="${pageContext.request.contextPath}/admin/operateurs" class="nav-link admin">
                <i class="fas fa-not-equal"></i>
                <span>Opérateurs</span>
            </a>
        </div>
    </div>
</nav>
