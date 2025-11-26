<%-- 
    Document   : Estadistiques
    Created on : 14 nov 2025, 11:47:45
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
        <title>Estadístiques</title>
    </head>
    <%
        List<Refugi> llistaCompleta = (List<Refugi>) request.getAttribute("llistaCompletaRefugis");
        String messageError = (String) request.getAttribute("messageError");
    %>
    <body>
        <h1>Estadístiques</h1>
        <%if (messageError != null) {%>
        <p style="color: red"><%=messageError%></p>
        <%} else {%>
            <%int totalAnimals = 0;%>
            <table>
            <%
                for (Refugi r : llistaCompleta) {
            %>
            <tr>
                <td><strong>Nom refugi: <%=r.getNom()%></strong></td>
                <td>Animals que pot acollir: <%=r.getTipusAnimal()%></td>
                <%if (r.getAnimals().isEmpty()) {%>
                <td>--Actualment no té animals--</td>
                <%} else if (r.getCapacitat() == r.getAnimals().size()) {%>
                <td>--Refugi PLE--</td>
                <%} else {%>
                <td>Places disponibles: <%=r.getCapacitat() - r.getAnimals().size()%></td>
                <%}%>
            </tr>
            <%if (!r.getAnimals().isEmpty()) { %>
            <tr>
                <td>Capacitat: <%=r.getCapacitat()%></td>
                <td>Animals Actuals: <%=r.getAnimals().size()%></td>
            </tr>
            <tr>
                <%
                    int bo = 0;
                    int regular = 0;
                    int greu = 0;

                    for (Animal a : r.getAnimals()) {

                        if ("BO".equals(a.getSalut())) {
                            bo++;
                        }
                        if ("REGULAR".equals(a.getSalut())) {
                            regular++;
                        }
                        if ("GREU".equals(a.getSalut())) {
                            greu++;
                        }

                    }
                %>
                
                <td>BO: <%=bo%></td>
                <td>REGULAR: <%=regular%></td>
                <td>GREU: <%=greu%></td>
            </tr>
            <%totalAnimals += r.getAnimals().size();%>
            <%
                }
            %>
            <%}%>
        </table>
        <h3>Total Animals: <%=totalAnimals%></h3>
        <%}%>
    </body>
</html>
