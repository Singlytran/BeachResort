package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.ResortDB;

@WebServlet("/register-login")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegisterServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone"); 
        String password = request.getParameter("password");
        PrintWriter out = response.getWriter();

        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        boolean isEmailValid = Pattern.matches(emailRegex, email);

        String phoneRegex = "^[0-9]{8,15}$";
        boolean isPhoneValid = Pattern.matches(phoneRegex, phone);

        if (!isEmailValid) {
            out.write("{\"success\":false,\"message\":\"Invalid email format.\"}");
            out.flush();
            return;
        }

        if (!isPhoneValid) {
            out.write("{\"success\":false,\"message\":\"Invalid phone number. Must be 8-15 digits.\"}");
            out.flush();
            return;
        }
        
        ResortDB db = new ResortDB();
        String result = db.addCustomer(firstName, lastName, email, phone, password);
        if ("success".equals(result)) {
            out.write("{\"success\":true,\"message\":\"Registration successful!\"}");
        } else {
            out.write("{\"success\":false,\"message\":\"" + result + "\"}");
        }
        out.flush();
    }
}
