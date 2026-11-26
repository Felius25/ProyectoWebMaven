<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro de Productos - Módulo Web</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { max-width: 400px; display: flex; flex-direction: column; gap: 10px; }
        input, button { padding: 8px; font-size: 14px; }
    </style>
</head>
<body>
    <h2>Registrar Nuevo Producto</h2>
    
    <!-- Formulario HTML conectado al Servlet mediante método POST -->
    <form action="ProductoServlet" method="POST">
        <label for="nombre">Nombre del producto:</label>
        <input type="text" id="nombre" name="nombre" required>

        <label for="categoria">Categoría:</label>
        <input type="text" id="categoria" name="categoria" required>

        <label for="precio">Precio:</label>
        <input type="number" step="0.01" id="precio" name="precio" required>

        <label for="stock">Cantidad en Stock:</label>
        <input type="number" id="stock" name="stock" required>

        <button type="submit">Guardar Producto</button>
    </form>

    <br>
    <!-- Enlace que ejecuta una petición HTTP GET al Servlet -->
    <a href="ProductoServlet?accion=listar">Ver listado de productos registrados (GET)</a>
</body>
</html>