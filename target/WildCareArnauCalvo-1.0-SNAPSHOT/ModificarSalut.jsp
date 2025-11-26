<%-- 
    Document   : ModificarSalut
    Created on : 11 nov 2025, 16:19:21
    Author     : arnau
--%>

<%@page import="com.mycompany.wildcarearnaucalvo.model.Animal"%>
<%@page import="com.mycompany.wildcarearnaucalvo.model.Refugi"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Modificar Salut</title>
    </head>
    <%
        List<Refugi> refugisAmbAnimals = (List< Refugi>) request.getAttribute("refugisAmbAnimals");
        String messageError = (String) request.getAttribute("messageError");
        Refugi refugi = (Refugi) request.getAttribute("llistaAnimals");
        Animal animalEscollit = (Animal) request.getAttribute("animalEscollit");
        String missatgeFinal = (String) request.getAttribute("missatgeFinal");
    %>
    <body>

        <h1>Modificar Salut</h1>
        <%
            if (messageError != null) {
        %>
        <p style="color: red"><%=messageError%></p>
        <%
        } else if (missatgeFinal != null) {%>
        <p><%=missatgeFinal%></p>
        <%} else if (animalEscollit != null) {%> 
        <form action="NewSalut" method="POST">
            <p></p>
            <h2><%=animalEscollit.getId()%> - <%=animalEscollit.getNom()%></h2>
            <p>Estat de salut actual: <%=animalEscollit.getSalut()%></p>
            <p>Estat de salut: 
                <select name="novaSalut">
                    <%if (!"BO".equals(animalEscollit.getSalut())) {%>
                        <option value="BO">BO</option>
                    <%}%>
                    <%if (!"REGULAR".equals(animalEscollit.getSalut())) {%>
                        <option value="REGULAR">REGULAR</option>
                    <%}%>
                    <%if (!"GREU".equals(animalEscollit.getSalut())) {%>
                        <option value="GREU">GREU</option>
                    <%}%>
                </select>
            </p>
            <input type="hidden" name="idAnimalEscollit" value="<%=animalEscollit.getId()%>">
            <input type="submit" name="modificarSalut" value="Modificar Salut">
        </form>
        <%} else if (refugi != null) {
        %>
        <p></p>
        <h2>Animals del Refugi: <%=refugi.getNom()%></h2>
        <table>
            <tr>
                <th>ID Animal</th>
                <th>Nom</th>
                <th>Estat de Salut</th>
            </tr>

            <%for (Animal a : refugi.getAnimals()) {%>
            <tr>
                <td><%=a.getId()%></td>
                <td><%=a.getNom()%></td>
                <td><%=a.getSalut()%></td>
                <td>
                    <form action="NewSalut" method="POST">
                        <input type="hidden" name="idAnimal" value="<%=a.getId()%>">
                        <input type="submit" name="animalEscollit" value="Modificar Salut">
                    </form>
                </td>
            </tr>
            <%}%>
        </table>
        <%} else {
        %>
        <form action="NewSalut" method="POST">
            <p>Escull el refugi per veure el llistat d'animals:
                <select name="refugi">
                    <%for (Refugi ref : refugisAmbAnimals) {%>
                    <option><%=ref.getNom()%></option>
                    <%}%>
                </select>
            </p>
            <p><input type="submit" name="refugiEscollit" value="Mostrar Animals"></p>
        </form>
        <%
            }
        %>
    </body>
</html>
