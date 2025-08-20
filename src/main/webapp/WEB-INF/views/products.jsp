
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="https://jakarta.ee/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Productos - ShopLite</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container py-4">
<div class="d-flex justify-content-between align-items-center mb-3">
  <h2>Productos</h2>
  <div>
    <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-secondary">Salir</a>
    <a href="${pageContext.request.contextPath}/app/products/new" class="btn btn-primary">Nuevo</a>
  </div>
</div>
<table class="table table-striped">
    <thead><tr><th>ID</th><th>Nombre</th><th>Descripción</th><th class="text-end">Precio</th><th></th></tr></thead>
    <tbody>
    <c:forEach items="${products}" var="p">
        <tr>
            <td>${p.id}</td>
            <td>${p.name}</td>
            <td>${p.description}</td>
            <td class="text-end">${p.price}</td>
            <td class="text-end">
              <a class="btn btn-sm btn-warning" href="${pageContext.request.contextPath}/app/products/edit?id=${p.id}">Editar</a>
              <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/app/products/delete?id=${p.id}">Eliminar</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<nav>
  <ul class="pagination">
    <c:forEach begin="0" end="${pages-1}" var="i">
      <li class="page-item ${i==page?'active':''}">
        <a class="page-link" href="?page=${i}">${i+1}</a>
      </li>
    </c:forEach>
  </ul>
</nav>
</body>
</html>
