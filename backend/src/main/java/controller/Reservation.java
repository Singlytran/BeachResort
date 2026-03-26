package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.ResortDB;

@WebServlet("/Reservation")
public class Reservation extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Reservation() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String customerEmail = request.getParameter("email");
        String roomName = request.getParameter("roomName"); 
        int guestCount = Integer.parseInt(request.getParameter("guest")); 
        Date checkIn = Date.valueOf(request.getParameter("checkIn")); 
        Date checkOut = Date.valueOf(request.getParameter("checkOut"));

        ResortDB db = new ResortDB();

        try {
            String resultMessage = db.reserveRoom(customerEmail, roomName, guestCount, checkIn, checkOut);

            if (resultMessage.equals("Reservation successful.")) {
                response.setStatus(HttpServletResponse.SC_OK);
                PrintWriter out = response.getWriter();
                out.print("{\"message\":\"" + resultMessage + "\"}");
                out.flush();
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                PrintWriter out = response.getWriter();
                out.print("{\"message\":\"" + resultMessage + "\"}");
                out.flush();
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            PrintWriter out = response.getWriter();
            out.print("{\"message\":\"An error occurred while processing the reservation.\"}");
            out.flush();
            e.printStackTrace();
        }
    }
}
