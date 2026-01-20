<%-- 
    Document   : result
    Created on : Jan 20, 2026, 9:53:04 PM
    Author     : admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            int number1 = (int) request.getAttribute("number1");
            int number2 = (int) request.getAttribute("number2");
            String operator = (String) request.getAttribute("operator");
            double result = (double) request.getAttribute("result");
            String error = (String) request.getAttribute("error");
            if(error == null) { %>
                <%= number1 %> <%= operator %> <%= number2 %> = <%= result %>
            <% } else { %>
                <%= error %>
            <% } %>
        
    </body>
</html>
