package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.ResortDB;
import model.Room;

@WebServlet("/rooms")
public class RoomServelet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ResortDB hotelManagementDB = new ResortDB();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        try {
            ArrayList<Room> rooms = hotelManagementDB.selectAll();
            System.out.println(rooms);

            if (rooms == null || rooms.isEmpty()) {
                out.print("[]");
                out.flush();
                return;
            }

            Collections.sort(rooms, Comparator.comparingInt(Room::getId));

            StringBuilder jsonBuilder = new StringBuilder("[");
            for (int i = 0; i < rooms.size(); i++) {
                Room room = rooms.get(i);
                jsonBuilder.append("{")
                        .append("\"id\":").append(room.getId()).append(",")
                        .append("\"name\":\"").append(room.getName()).append("\",")
                        .append("\"total_rooms\":").append(room.getTotal_rooms()).append(",")
                        .append("\"price\":").append(room.getPrice()).append(",")
                        .append("\"maxGuest\":").append(room.getMax_guest()).append(",")
                        .append("\"typeName\":\"").append(room.getRoomType()).append("\",")
                        .append("\"extras\":\"").append(room.getExtras() != null ? room.getExtras() : "").append("\"")
                        .append("}");
                if (i < rooms.size() - 1) {
                    jsonBuilder.append(",");
                }
            }
            jsonBuilder.append("]");

            out.print(jsonBuilder.toString());
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\":\"Server error occurred.\"}");
        } finally {
            out.flush();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

