<%-- 
    Document   : AltaAnimal
    Created on : 24 oct 2025, 16:11:05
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
        <title>Afegir Animal</title>
    </head>
    <body>
        <form action="NewAnimal" method="POST">
            <h1>Afegir Animal</h1>
            <p>Nom:<input type="text" name="nom" maxlength="200" required></p>
            <p>Tipus Animal:
                <select name="tipus" required>
                    <option value="MAMIFERS">MAMIFERS</option>
                    <option value="OCELLS">OCELLS</option>
                </select>
            </p>
            <p>Any ingres:<input type="number" name="any" min="1944" required></p>
            <p>Estat de salut:
                <select name="estat" required>
                    <option value="BO">BO</option>
                    <option value="REGULAR">REGULAR</option>
                    <option value="GREU">GREU</option>
                </select>
            </p>
            <P>És bebe?<input type="checkbox" name="esBebe"></P>
                <%
                    List<Refugi> refugis = (List< Refugi>) request.getAttribute("llistaRefugis");
                %>
            <p>Refugi:
                <select name="refugi">
                    <%for (Refugi refugi : refugis) {%>
                        <option><%=refugi.getNom()%></option>
                    <%}%>
                </select>
            </p>
            <p><input type="submit" name="alta" value="Afegir"></p>
                <%
                    String message = (String) request.getAttribute("message");
                    String messageError = (String) request.getAttribute("messageError");
                    String color;
                    if (message != null) {
                        color = "black";
                %>
            <p style="color: <%=color%>; font-weight: bold">
                <%=message%>
            </p>
            <%
            } else if (messageError != null) {
                color = "red";
            %>
            <p style="color: <%=color%>; font-weight: bold">
                <%=messageError%>
            </p>
            <%
                }
            %>
        </form>
    </body>
</html>
