package model;

public class Room {
    private int id;
    private String name;
    private int total_rooms;
    private int price;
    private int max_guest;
    private String roomType;
    private String extras;
    
    public Room() {
        super();
    }
    
    public Room(int id,String name, int totalRooms, int price, int maxGuests, String roomType, String extras) {
    	super();
        this.id = id;
        this.name = name;
        this.total_rooms = totalRooms;
        this.price = price;
        this.max_guest = maxGuests;
        this.roomType = roomType;
        this.extras = extras;
    }

    public Room(int id, String name, int total_rooms, int price, int max_guest, String roomType) {
        super();
        this.id = id;
        this.name = name;
        this.total_rooms = total_rooms;
        this.price = price;
        this.max_guest = max_guest;
        this.roomType = roomType;
        this.extras = new String();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTotal_rooms() {
        return total_rooms;
    }

    public void setTotal_rooms(int total_rooms) {
        this.total_rooms = total_rooms;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getMax_guest() {
        return max_guest;
    }

    public void setMax_guest(int max_guest) {
        this.max_guest = max_guest;
    }

    public String getExtras() {
        return extras;
    }

    public void setExtras(String extras) {
        this.extras = new String(extras);
    }
}
