/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.wildcarearnaucalvo.controller;

import com.mycompany.wildcarearnaucalvo.dao.WildCareDAO;
import com.mycompany.wildcarearnaucalvo.model.Animal;
import com.mycompany.wildcarearnaucalvo.model.Refugi;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author arnau
 */
@WebServlet(name = "RefugisInfo", urlPatterns = {"/RefugisInfo"})
public class RefugisInfo extends HttpServlet {

    WildCareDAO instance = WildCareDAO.getInstance();

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Refugi> allRefugis = instance.getAllRefugis();
            if (allRefugis.isEmpty()) {
                request.setAttribute("messageError", "ERROR: No hi ha refugis registrats.");
            } else {
                request.setAttribute("allRefugis", allRefugis);
            }
        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("messageError", ex.getMessage());
        }
        request.getRequestDispatcher("/InfoRefugis.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            if (request.getParameter("infoRefugi") != null) {
                String nomRefugi = request.getParameter("refugiSeleccionat");
                Refugi refugi = instance.getRefugiByName(nomRefugi);
                refugi.setAnimals(instance.getAnimalsWithNameRefugi(nomRefugi));
                request.setAttribute("refugi", refugi);
            }
        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("messageError", ex.getMessage());
        }
        request.getRequestDispatcher("/InfoRefugis.jsp").forward(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
