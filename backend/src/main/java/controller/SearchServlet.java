package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.ResortDB;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SearchServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Lấy tham số từ request
        String checkInDateStr = request.getParameter("checkInDate");
        String checkOutDateStr = request.getParameter("checkOutDate");
        String roomType = request.getParameter("roomType"); 

        if (roomType == null || roomType.isEmpty()) {
            roomType = "default"; 
        }

        Date checkIn = null;
        Date checkOut = null;

        // Định dạng ngày
        try {
            checkIn = Date.valueOf(checkInDateStr);
        } catch (IllegalArgumentException | NullPointerException e) {
            checkIn = new Date(System.currentTimeMillis());
        }

        try {
            checkOut = Date.valueOf(checkOutDateStr);
        } catch (IllegalArgumentException | NullPointerException e) {
            checkOut = new Date(checkIn.getTime() + (1000 * 60 * 60 * 24));
        }

        // Đảo ngược ngày nếu cần
        if (checkIn.after(checkOut)) {
            Date temp = checkIn;
            checkIn = checkOut;
            checkOut = temp;
        }

        // Tìm kiếm phòng trống trong cơ sở dữ liệu
        ResortDB hotelManagementDB = new ResortDB();
        ArrayList<String> availableRooms = hotelManagementDB.searchAvailableRooms(checkIn, checkOut, roomType);

        // Xây dựng JSON
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("[");

        for (int i = 0; i < availableRooms.size(); i++) {
            String roomName = availableRooms.get(i);

            jsonBuilder.append("{")
                       .append("\"name\":\"").append(roomName).append("\"")
                       .append("}");

            if (i < availableRooms.size() - 1) {
                jsonBuilder.append(",");
            }
        }

        jsonBuilder.append("]");

        // Gửi JSON về client
       
        PrintWriter out = response.getWriter();
        out.print(jsonBuilder);
        out.flush();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

