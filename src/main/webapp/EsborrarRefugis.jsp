<%-- 
    Document   : EsborrarRefugis
    Created on : 13 nov 2025, 17:06:14
    Author     : arnau
--%>

<%@page import="com.mycompany.wildcarearnaucalvo.model.Refugi"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Esborrar Refugi</title>
    </head>
    <%
        String messageError = (String) request.getAttribute("messageError");
        List<Refugi> refugisBuits = (List<Refugi>) request.getAttribute("refugisBuits");
    %>
    <body>
        <form action="DeleteRefugi" method="POST">
            <h1>Esborrar Refugi</h1>
            <%if (messageError != null) {%>
            <p style="color: red"><%=messageError%></p>
            <%} else {%>
            <p>Escull el refugi per esborrar: 
                <select name="borrarRefugi">
                    <%for (Refugi r : refugisBuits) {%>
                    <option><%=r.getNom()%></option>
                    <%}%>
                </select> 
            </p>
            <input type="submit" name="esborrar" value="Esborrar Refugi">
            <%}%>
        </form>
    </body>
</html>
