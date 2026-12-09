package org.lambda.problem;

public class Hotel {
    private int id;
    private String location;
    enum HotelType {
        LUXURY, BUDGET, RESORT, HOSTEL
    }

    

    private HotelType hotelType;
    public Hotel(int id, String location, HotelType hotelType) {
        this.id = id;
        this.location = location;
        this.hotelType = hotelType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public HotelType getHotelType() {
        return hotelType;
    }

    public void setHotelType(HotelType hotelType) {
        this.hotelType = hotelType;
    }
   @Override
   public String toString(){
       System.out.println("toString called...");
       return "Hotel [id=" + id + ", location=" + location + ", hotelType=" + hotelType + "]";
   }
}
