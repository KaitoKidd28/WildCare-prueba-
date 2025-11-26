<%-- 
    Document   : AltaRefugi
    Created on : 17 oct 2025, 16:20:18
    Author     : arnau
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Afegir Refugi</title>
    </head>
    <body>
        <form action="NewRefugi" method="POST">
            <h1>Afegir Refugi</h1>
            <p>Nom:<input type="text" name="nomRefugi" maxlength="200" required></p>
            <p>Tipus Animal:
                <select name="tipus">
                    <option value="MAMIFERS">MAMIFERS</option>
                    <option value="OCELLS">OCELLS</option>
                </select>
            </p>
            <p>Capacitat:<input type="number" min="1" max="2000" name="capacitat" required></p>
            <p><input type="submit" name="alta" value="Afegir"></p>
            <%
                String messageCorrect = (String) request.getAttribute("messageCorrect");
                String messageError = (String) request.getAttribute("messageError");
                if (messageError != null) {
            %>
                    <p style="color: red"><%=messageError%></p>
            <%} else if (messageCorrect != null) {%>
                    <p><%=messageCorrect%></p>
            <%}%>
        </form>
    </body>
</html>
