/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model.proyecto.controller;

import com.model.proyecto.dao.ProductoDAO;
import com.model.proyecto.model.Producto;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO productoDao = new ProductoDAO();

    // MÉTODO GET: Se usa para consultar/listar registros y redirigir al JSP
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if ("eliminar".equals(accion)) {
            int idProducto = Integer.parseInt(request.getParameter("id"));
            productoDao.eliminarProducto(idProducto);
        }

        // Consultar la lista actualizada en MySQL y enviarla a la vista JSP
        List<Producto> listaProductos = productoDao.listarProductos();
        request.setAttribute("listaProductos", listaProductos);
        request.getRequestDispatcher("listarProductos.jsp").forward(request, response);
    }

    // MÉTODO POST: Se usa para procesar el envío del formulario HTML (Insertar)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        // 1. Capturar datos enviados desde los inputs del formulario HTML
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        // 2. Crear objeto del Modelo y guardarlo mediante el DAO
        Producto nuevoProducto = new Producto(nombre, categoria, precio, stock);
        boolean registrado = productoDao.registrarProducto(nuevoProducto);

        // 3. Enviar mensaje de confirmación a la vista JSP
        if (registrado) {
            request.setAttribute("mensaje", "Producto registrado correctamente.");
        } else {
            request.setAttribute("mensaje", "Error al registrar el producto.");
        }

        // Recargar lista y mostrar resultado en listarProductos.jsp
        List<Producto> listaProductos = productoDao.listarProductos();
        request.setAttribute("listaProductos", listaProductos);
        request.getRequestDispatcher("listarProductos.jsp").forward(request, response);
    }
}