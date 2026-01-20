/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "CalculaterServlet", urlPatterns = {"/Calculate"})
public class CalculaterServlet extends HttpServlet {



    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String number1 = request.getParameter("number1");
        String number2 = request.getParameter("number2");
        String operator = request.getParameter("operator");
        
        int num1 = Integer.parseInt(number1);
        int num2 = Integer.parseInt(number2);
        
        double result = 0;
        String error = null;
        
        if(operator.equals("/") && num2 == 0) {
            error = "Không thể chia cho 0";
        } else {
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = (double) num1 / num2;
                    break;
                default:
                    throw new AssertionError();
            }
        }
        
        request.setAttribute("number1", num1);
        request.setAttribute("number2", num2);
        request.setAttribute("operator", operator);
        request.setAttribute("result", result);
        request.setAttribute("error", error);
        
        request.getRequestDispatcher("result.jsp").forward(request, response);
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
   
}
