package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import database.ResortDB;
import model.Customer;

@WebServlet("/customerInfo")
public class CustomerInfoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CustomerInfoServlet() {
        super();
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        ResortDB hotelDB = new ResortDB();

        Customer customer = hotelDB.selectCustomerByEmail(email);

        StringBuilder jsonBuilder = new StringBuilder();
        
        if (customer != null) {
        	jsonBuilder.append("{")
		            .append("\"first_name\":\"").append(customer.getFirstName()).append("\",")
		            .append("\"last_name\":\"").append(customer.getLastName()).append("\",")
		            .append("\"email\":\"").append(customer.getEmail()).append("\",")
		            .append("\"phone_no\":\"").append(customer.getPhone()).append("\",") 
		            .append("\"user_level\":\"").append(customer.getUserLevel()).append("\",")
		            .append("\"password\":\"").append(customer.getPassword()).append("\"")
		            .append("}");
        } else {
            jsonBuilder.append("{\"error\":\"User not found.\"}");
        }



        PrintWriter out = response.getWriter();
        out.print(jsonBuilder.toString());
        out.flush();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
