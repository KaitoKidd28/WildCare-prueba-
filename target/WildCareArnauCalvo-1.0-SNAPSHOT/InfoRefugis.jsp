<%-- 
    Document   : InfoRefugis
    Created on : 13 nov 2025, 20:44:58
    Author     : arnau
--%>

<%@page import="com.mycompany.wildcarearnaucalvo.model.Animal"%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.wildcarearnaucalvo.model.Refugi"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Informació Refugi</title>
    </head>
    <%
        String messageError = (String) request.getAttribute("messageError");
        List<Refugi> allRefugis = (List<Refugi>) request.getAttribute("allRefugis");
        Refugi refugiEscollit = (Refugi) request.getAttribute("refugi");
    %>
    <body>
        <h1>Informació del Refugi</h1>
        <%if (messageError != null) {%>
        <p style="color: red"><%=messageError%></p>
        <%} else if (refugiEscollit != null) {%>
        <p>Nom del refugi: <%=refugiEscollit.getNom()%></p>
        <p>Tipus d'animal que pot tenir: <%=refugiEscollit.getTipusAnimal()%></p>
        <%if (refugiEscollit.getAnimals().isEmpty()) {%>
        <p>==> No hi ha animals registrats <==</p>
        <p>Capacitat disponible: <%=refugiEscollit.getCapacitat()%></p>
        <%} else {%>
        <p>=== ANIMALS DEL RECINTE ===</p>
        <table>
            <%for (Animal animal : refugiEscollit.getAnimals()) {%>
            <tr>
                <td>ID: <%=animal.getId()%></td>
                <td>Nom: <%=animal.getNom()%></td>
                <td>Any: <%=animal.getAnyIngres()%></td>
                <td>Estat de Salut: <%=animal.getSalut()%></td>
                <td>Bebé: 
                    <%if (animal.isEsBebe()) {%>
                    SI
                    <%} else {%>
                    NO
                    <%}%>
                </td>
            </tr>
            <%}%>
        </table>
        <p>==> Capacitat màxima: <%=refugiEscollit.getCapacitat()%> Animals: <%=refugiEscollit.getAnimals().size()%> Capacitat actual: <%=refugiEscollit.getCapacitat() - refugiEscollit.getAnimals().size()%></p>
        <%}%>
        <%} else {%>
        <form action="RefugisInfo" method="POST">
            <p>Escull el refugi per veure la seva informació:
                <select name="refugiSeleccionat">
                    <%for (Refugi r : allRefugis) {%>
                    <option value="<%=r.getNom()%>"><%=r.getNom()%></option>
                    <%}%>
                </select>
            </p>
            <input type="submit" name="infoRefugi" value="Informacio Refugi">
        </form>
        <%}%>
    </body>
</html>
