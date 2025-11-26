<%-- 
    Document   : Error
    Created on : 28 oct 2025, 17:44:00
    Author     : arnau
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Error.jsp</title>
    </head>
    <body>
        <%
            String titol = (String) request.getAttribute("titol");
            String message = (String) request.getAttribute("message");
        %>
        <% if (titol != null) {%>
            <h1><%=titol%></h1>
        <%}%>
        <%if (message != null) {%>
            <p style="color: red;font-weight: bold"><%=message%></p>
        <%}%>
    </body>
</html>
