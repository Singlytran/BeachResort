package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.ResortDB;
import model.ReservationHistory;

@WebServlet("/reservationHistory")
public class ReservationHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ReservationHistoryServlet() {
        super();
    }

    private ResortDB hotelManagementDB = new ResortDB();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");

        String email = request.getParameter("email");

        List<ReservationHistory> reservations = hotelManagementDB.getReservationHistoryByEmail(email);

        StringBuilder jsonBuilder = new StringBuilder();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        if (!reservations.isEmpty()) {
            jsonBuilder.append("[");
            for (int i = 0; i < reservations.size(); i++) {
                ReservationHistory reservation = reservations.get(i);
                jsonBuilder.append("{")
                           .append("\"reservation_id\":").append(reservation.getReservationId()).append(",") // Thêm reservation_id vào JSON
                           .append("\"room_name\":\"").append(reservation.getRoomName()).append("\",")
                           .append("\"check_in\":\"").append(dateFormat.format(reservation.getCheckIn())).append("\",")
                           .append("\"check_out\":\"").append(dateFormat.format(reservation.getCheckOut())).append("\",")
                           .append("\"reservation_status\":\"").append(reservation.getReservationStatus()).append("\",")
                           .append("\"room_price\":").append(reservation.getRoomPrice()) 
                           .append("}");
                if (i < reservations.size() - 1) {
                    jsonBuilder.append(",");
                }
            }
            jsonBuilder.append("]");
        } else {
            jsonBuilder.append("{\"error\":\"No reservations found.\"}");
        }

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Gửi kết quả JSON cho client
        PrintWriter out = response.getWriter();
        out.print(jsonBuilder.toString());
        out.flush();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

