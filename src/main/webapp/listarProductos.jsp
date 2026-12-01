<%@page import="java.util.List"%>
<%@page import="com.model.proyecto.model.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Listado de Productos</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 40px;
            }
            table {
                border-collapse: collapse;
                width: 80%;
                margin-top: 20px;
            }
            th, td {
                border: 1px solid #ccc;
                padding: 10px;
                text-align: left;
            }
            th {
                background-color: #f4f4f4;
            }
        </style>
    </head>
    <body>
        <h2>Productos Registrados en Base de Datos</h2>

        <%-- Elemento JSP: Mostrar mensaje enviado desde el Servlet --%>
        <% String mensaje = (String) request.getAttribute("mensaje");
        if (mensaje != null) {%>
        <p style="color: green;"><strong><%= mensaje%></strong></p>
                <% } %>

        <a href="index.jsp">Volver al formulario de registro</a>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Categoría</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th>Acciones (GET)</th>
                </tr>
            </thead>
            <tbody>
                <%-- Elemento JSP: Recuperar e iterar la lista enviada por request.setAttribute --%>
                <%
                    List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");
                    if (lista != null && !lista.isEmpty()) {
                        for (Producto p : lista) {
                %>
                <tr>
                    <td><%= p.getIdProducto()%></td>
                    <td><%= p.getNombre()%></td>
                    <td><%= p.getCategoria()%></td>
                    <td>$ <%= p.getPrecio()%></td>
                    <td><%= p.getStock()%></td>
                    <td>
                        <a href="ProductoServlet?accion=eliminar&id=<%= p.getIdProducto()%>">Eliminar</a>
                    </td>
                </tr>
                <%
                    }
                } else {
                %>
                <tr>
                    <td colspan="6">No hay productos registrados.</td>
                </tr>
                <% }%>
            </tbody>
        </table>
    </body>
</html>