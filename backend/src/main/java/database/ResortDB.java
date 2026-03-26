package database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Customer;
import model.ReservationHistory;
import model.Room;

public class ResortDB {
	public ArrayList<String> searchAvailableRooms(Date checkIn, Date checkOut, String roomType) {
	    ArrayList<String> availableRooms = new ArrayList<>();
	    String sql = "{CALL SearchAvailableRooms(?, ?, ?)}";
	    try (Connection conn = JBDCUtil.getConnection(); 
	         CallableStatement stmt = conn.prepareCall(sql)) {

	        stmt.setDate(1, checkIn);
	        stmt.setDate(2, checkOut);
	        stmt.setString(3, roomType);

	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            String name = rs.getString("room_name");
	            availableRooms.add(name);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return availableRooms;
	}
	
	public ArrayList<Room> selectAll() {
	    ArrayList<Room> rooms = new ArrayList<>();
	    try {
	        Connection connection = JBDCUtil.getConnection();

	        String sql = "{CALL GetRoomDetails()}";

	        CallableStatement cs = connection.prepareCall(sql);
	        ResultSet rs = cs.executeQuery();

	        while (rs.next()) {
	            String name = rs.getString("room_name");
	            int totalRooms = rs.getInt("total_rooms");
	            int price = rs.getInt("room_price");
	            int maxGuests = rs.getInt("max_guests");
	            String roomType = rs.getString("room_type");
	            String extras = rs.getString("extras"); 

	            Room room = new Room(0, name, totalRooms, price, maxGuests, roomType, extras != null ? extras : "");
	            rooms.add(room);
	        }

	        JBDCUtil.closeConnection(connection);
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return rooms;
	}


    
	public String reserveRoom(String customerEmail, String roomName, int guest, Date checkIn, Date checkOut) {
	    String sql = "{CALL ReserveRoom(?, ?, ?, ?, ?)}"; 
	    String errorMessage = null;
	    
	    try (Connection conn = JBDCUtil.getConnection(); 
	         CallableStatement stmt = conn.prepareCall(sql)) {

	        stmt.setString(1, customerEmail);
	        stmt.setString(2, roomName);
	        stmt.setInt(3, guest);
	        stmt.setDate(4, checkIn);
	        stmt.setDate(5, checkOut);

	        stmt.executeUpdate();
	        errorMessage = "Reservation successful.";
	    } catch (SQLException e) {
	        errorMessage = "Room is not available or another problem";
	    }
	    return errorMessage;
	}

    
    public void cancelReservation(int reservationId) {
        String sql = "{CALL CancelReservation(?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, reservationId);
            stmt.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public String addCustomer(String firstName, String lastName, String email, String phone, String password) {
        String sql = "{CALL AddCustomer(?, ?, ?, ?, ?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, password);

            stmt.execute();
            return "success";

        } catch (SQLException e) {
            if ("45000".equals(e.getSQLState())) {
                return e.getMessage(); 
            }
            return "Database error occurred.";
        }
    }

    
    public Customer selectCustomerByEmail(String email) {
        Customer customer = null;
        String sql = "{CALL SelectCustomerByEmail(?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                customer = new Customer();
                customer.setFirstName(rs.getString("first_name"));
                customer.setLastName(rs.getString("last_name"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone_no"));
                customer.setPassword(rs.getString("password"));
                customer.setUserLevel(rs.getString("user_level"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customer;
    }


    
    public String updateCustomer(String oldEmail, String newEmail, String firstName, String lastName, String phone, String password) {
        String sql = "{CALL UpdateCustomer(?, ?, ?, ?, ?, ?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, oldEmail);
            stmt.setString(2, newEmail);
            stmt.setString(3, firstName);
            stmt.setString(4, lastName);
            stmt.setString(5, phone);
            stmt.setString(6, password);

            stmt.execute();
            return "Customer information updated successfully.";  
            
        } catch (SQLException e) {
          
            if ("45000".equals(e.getSQLState())) {
                return e.getMessage();  
            }
            return "Database error occurred.";
        }
    }

    
    public double calculateTotalAmount(String email) {
        double totalAmount = 0.0;
        String sql = "{? = CALL CalculateTotalAmount(?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.registerOutParameter(1, Types.DECIMAL);

            stmt.setString(2, email);

            stmt.execute();

            totalAmount = stmt.getDouble(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totalAmount;
    }

    
    public List<ReservationHistory> getReservationHistoryByEmail(String email) {
        List<ReservationHistory> reservationHistoryList = new ArrayList<>();
        String sql = "{CALL GetReservationHistory(?)}";

        try (Connection conn = JBDCUtil.getConnection(); 
             CallableStatement stmt = conn.prepareCall(sql)) {

            // Set the email parameter
            stmt.setString(1, email);

            // Execute the stored procedure
            ResultSet rs = stmt.executeQuery();

            // Process the result set
            while (rs.next()) {
                ReservationHistory reservationHistory = new ReservationHistory();

                // Otherwise, add reservation details
                reservationHistory.setReservationId(rs.getInt("reservation_id"));
                reservationHistory.setCheckIn(rs.getDate("check_in"));
                reservationHistory.setCheckOut(rs.getDate("check_out"));
                reservationHistory.setRoomId(rs.getInt("room_id"));
                reservationHistory.setRoomName(rs.getString("room_name"));
                reservationHistory.setRoomPrice(rs.getDouble("room_price"));
                reservationHistory.setMaxGuests(rs.getInt("max_guests"));
                reservationHistory.setReservationStatus(rs.getString("reservation_status"));

                reservationHistoryList.add(reservationHistory);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reservationHistoryList;
    }

}
