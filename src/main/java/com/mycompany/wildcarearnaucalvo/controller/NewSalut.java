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
@WebServlet(name = "NewSalut", urlPatterns = {"/NewSalut"})
public class NewSalut extends HttpServlet {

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
            List<Refugi> refugisAmbAnimals = instance.getRefugisWithAnimals();
            if (refugisAmbAnimals.isEmpty()) {
                request.setAttribute("messageError", "ERROR: No hi ha refugis amb animals");
            } else {
                request.setAttribute("refugisAmbAnimals", refugisAmbAnimals);
            }

        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("messageError", ex.getMessage());
        }
        request.getRequestDispatcher("/ModificarSalut.jsp").forward(request, response);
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
            if (request.getParameter("refugiEscollit") != null) {
                String nomRefugi = request.getParameter("refugi");
                Refugi refugi = instance.getRefugiByName(nomRefugi);
                refugi.setAnimals(instance.getAnimalsWithNameRefugi(nomRefugi));
//                List<Animal> animalsRefugi = instance.getAnimalsWithNameRefugi(nomRefugi);
                request.setAttribute("llistaAnimals", refugi);
            } else if (request.getParameter("animalEscollit") != null) {
                int idAnimal = Integer.parseInt(request.getParameter("idAnimal"));
                Animal animalEscollit = instance.getAnimalWithId(idAnimal);
                request.setAttribute("animalEscollit", animalEscollit);
            } else if (request.getParameter("modificarSalut") != null) {
                String novaSalut = request.getParameter("novaSalut");
                int idAnimalEscollit = Integer.parseInt(request.getParameter("idAnimalEscollit"));
                instance.actualitzarSalutPerId(idAnimalEscollit, novaSalut);
                request.setAttribute("missatgeFinal", "Salut modificada.");
            }
        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("messageError", ex.getMessage());
        }
        request.getRequestDispatcher("/ModificarSalut.jsp").forward(request, response);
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
