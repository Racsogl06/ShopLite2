
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="https://jakarta.ee/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Producto</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="container py-4">
  <h2><c:if test="${empty product}">Nuevo</c:if><c:if test="${not empty product}">Editar</c:if> Producto</h2>
  <form method="post" action="${pageContext.request.contextPath}/app/products">
    <input type="hidden" name="id" value="${product.id}"/>
    <div class="mb-3">
      <label class="form-label">Nombre</label>
      <input class="form-control" name="name" value="${product.name}" required/>
    </div>
    <div class="mb-3">
      <label class="form-label">Descripción</label>
      <textarea class="form-control" name="description" required>${product.description}</textarea>
    </div>
    <div class="mb-3">
      <label class="form-label">Precio</label>
      <input class="form-control" name="price" type="number" step="0.01" value="${product.price}"/>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/app/products">Cancelar</a>
    <button class="btn btn-primary">Guardar</button>
  </form>
</body>
</html>
