<%-- 
    Document   : index
    Created on : Jan 20, 2026, 9:03:06 PM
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
        <h1>Máy tính cá nhân</h1>
        <form action="Calculate" method="GET">
            Number 1:<input type="number" name="number1" value=""/><br>
            <select name="operator">
                <option value="+">+</option>
                <option value="-">-</option>
                <option value="*">*</option>
                <option value="/">/</option>
            </select><br>
            Number 2:<input type="number" name="number2" value="" /><br>
            <input type="submit" value="Tính" />
        </form>
    </body>
</html>
