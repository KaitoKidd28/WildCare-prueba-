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
@WebServlet(name = "NewAnimal", urlPatterns = {"/NewAnimal"})
public class NewAnimal extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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
            List<Refugi> refugiDisponibles = WildCareDAO.getInstance().getRefugisAmbCapacitat();

            if (refugiDisponibles.isEmpty()) {
                request.setAttribute("titol", "Afegir Animal");
                request.setAttribute("message", "ERROR: No hi ha refugis registrats o amb capacitat.");
                request.getRequestDispatcher("/Error.jsp").forward(request, response);
            } else {
                request.setAttribute("llistaRefugis", refugiDisponibles);
                request.getRequestDispatcher("/AltaAnimal.jsp").forward(request, response);
            }
        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("titol", "Error del Sistema");
            request.setAttribute("message", ex.getMessage());
            request.getRequestDispatcher("/Error.jsp").forward(request, response);
        }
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
        String nomAnimal = request.getParameter("nom");
        String tipus = request.getParameter("tipus");
        int any = Integer.parseInt(request.getParameter("any"));
        String estat = request.getParameter("estat");
        boolean esBebe = request.getParameter("esBebe") != null;
        String nomRefugi = request.getParameter("refugi");

        Animal animalIntroduit = new Animal(nomAnimal, tipus, any, estat, esBebe);

        try {
            Refugi refugiSeleccionat = WildCareDAO.getInstance().getRefugiByName(nomRefugi);
            List<Refugi> refugiDisponibles = WildCareDAO.getInstance().getRefugisAmbCapacitat();

            if (refugiSeleccionat == null) {
                request.setAttribute("messageError", "ERROR: El refugi seleccionat no existeix.");
                request.setAttribute("llistaRefugis", refugiDisponibles);

            } else if (!tipus.equals(refugiSeleccionat.getTipusAnimal())) {
                request.setAttribute("messageError", "ERROR: Un animal de tipus " + tipus + " no pot anar a un refugi de tipus " + refugiSeleccionat.getTipusAnimal() + ".");
                request.setAttribute("llistaRefugis", refugiDisponibles);

            } else {
                WildCareDAO.getInstance().insertAnimal(animalIntroduit, nomRefugi);
                List<Refugi> refugiDisponiblesActualitzat = WildCareDAO.getInstance().getRefugisAmbCapacitat();
                if (refugiDisponiblesActualitzat.isEmpty()) {
                    request.setAttribute("titol", "Afegir Animal");
                    request.setAttribute("message", "ERROR: No hi ha refugis amb capacitat.");
                    request.getRequestDispatcher("/Error.jsp").forward(request, response);
                    return; //Esto Maria lo pongo porque como lo he hecho yo redirigo a un error.jsp y altaAnimal.jsp, me funcioan y no peta el programa pero claro entiendo que el mensaje del log lanzando excepcion no es correcto, hago dos forward y no sabia como hacerlo, se podía hacer en un mismo jsp lo sé, si es mala practica o erroneo escribemelo en las notas de la practica porfa :) igual en los otros apartaods lo haré de otra forma

                } else {
                    request.setAttribute("llistaRefugis", refugiDisponiblesActualitzat);
                    request.setAttribute("message", "Animal registrat correctament!");
                }
            }
            request.getRequestDispatcher("/AltaAnimal.jsp").forward(request, response);
        } catch (SQLException | ClassNotFoundException ex) {
            request.setAttribute("titol", "Error del Sistema");
            request.setAttribute("message", ex.getMessage());
            request.getRequestDispatcher("/Error.jsp").forward(request, response);

        }

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Este servlet lo he usado para gestionar la creación de animales, hace de controlador, he decidido tener lo máximo de lógica en el y evitar-lo en la vista (jsp)";
    }// </editor-fold>

}
