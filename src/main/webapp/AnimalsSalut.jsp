<%-- 
    Document   : AnimalsSalut
    Created on : 14 nov 2025, 0:05:13
    Author     : arnau
--%>

<%@page import="com.mycompany.wildcarearnaucalvo.model.Refugi"%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.wildcarearnaucalvo.model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Animals per Salut</title>
    </head>
    <%
        String messageError = (String) request.getAttribute("messageError");
        List<Refugi> refugis = (List<Refugi>) request.getAttribute("llistaRefugisAgrupada");
        String salutAgafada = (String) request.getAttribute("salutAgafada");
    %>
    <body>
        <h1>Animals per salut</h1>
        <%
            if (messageError != null) {
        %>
        <p style="color: red"><%=messageError%></p>
        <%
        } else {
        %>
        <form action="AnimalsPerSalut" method="POST">
            <p>Estat de salut: 
                <select name="salut">
                    <option value="BO">BO</option>
                    <option value="REGULAR">REGULAR</option>
                    <option value="GREU">GREU</option>
                </select>
            </p>
            <input type="submit" value="Veure animals">
        </form>
        
        <%
            if (refugis != null) {
        %>
            <%
                if (refugis.isEmpty()) {
            %>
            <p style="color: red">ERROR: NO hi ha animals amb la salut <%=salutAgafada%></p>
            <%
            } else {
            %>
            <h2>=== ANIMALS AMB ESTAT DE SALUT <%=salutAgafada%> ===</h2>
            <%int count = 0;%>
            <%
                for (Refugi r : refugis) {
            %>
            
            <p>Refugi: <%=r.getNom()%></p>
            <%
                for (Animal a : r.getAnimals()) {
            %>
            <p>ID: <%=a.getId()%> Nom: <%=a.getNom()%></p>
            <%count++;%>
            <%
                }
            %>
            <p>---------------------------------------------------------</p>
            <%
                }
            %>
            <p>Total Animals: <%=count%></p>
            <%
                }
            %>
            <%
                }
            %>
        <%
            }
        %>
        
    </body>
</html>
