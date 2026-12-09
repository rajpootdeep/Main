package org.lambda.problem;

import java.util.ArrayList;
import java.util.List;

public class HotelService {
    public static void main(String[] args) {
        List<Hotel> hotels = new ArrayList<Hotel>();

        hotels.add(new Hotel(1, "New York", Hotel.HotelType.LUXURY));
        hotels.add(new Hotel(2, "Patna", Hotel.HotelType.BUDGET));
        hotels.add(new Hotel(2, "Patna", Hotel.HotelType.HOSTEL));
        hotels.add(new Hotel(2, "Patna", Hotel.HotelType.RESORT));
        hotels.add(new Hotel(2, "Kudra", Hotel.HotelType.BUDGET));

//        System.out.println("Hotels in Budget" + HotelService.filterHotelsByType(new FilterByType(), hotels));
//        System.out.println("Hotels in Patna" + HotelService.filterHotelsByLocation(new FilteringCondition(){
//            @Override
//            public boolean someFilteringFunction(Hotel hotel)
//            {
//                return hotel.getLocation().equals("Patna");
//            }
//        },hotels));

        FilteringCondition filteringConditionLambda = hotel -> hotel.getLocation().equals("Patna");
        System.out.println("Hotels in Patna" + HotelService.filterHotelsByLocation(filteringConditionLambda, hotels)); 

        System.out.println("Hotels in Patna" + HotelService.filterHotelsByLocation((Hotel hotel) -> {
            return hotel.getLocation().equals("Patna");
        },hotels));

    }


//    private static List<Hotel> filterHotelsByType(Enum type, List<Hotel> hotels) {
//
//        List<Hotel> filteredHotels = new ArrayList<>();
//        for (Hotel hotel : hotels) {
//
//            if (hotel.getHotelType().equals(type)) {
//                filteredHotels.add(hotel);
//            }
//        }
//        return filteredHotels;
//    }
//
//    private static List<Hotel> filterHotelsByLocation(String location, List<Hotel> hotels) {
//
//        List<Hotel> filteredHotels = new ArrayList<>();
//        for (Hotel hotel : hotels) {
//
//            if (hotel.getLocation().equals(location)) {
//                filteredHotels.add(hotel);
//            }
//        }
//        return filteredHotels;
//    }

    private static List<Hotel> filterHotelsByLocation(FilteringCondition flt, List<Hotel> hotels) {
        List<Hotel> filteredHotels = new ArrayList<>();
        for (Hotel hotel : hotels) {

            if (flt.someFilteringFunction(hotel)) {
                filteredHotels.add(hotel);
            }
        }
        return filteredHotels;
    }
    private static List<Hotel> filterHotelsByType(FilteringCondition filteringCondition, List<Hotel> hotels) {

        List<Hotel> filteredHotels = new ArrayList<>();
        for (Hotel hotel : hotels) {

            if (filteringCondition.someFilteringFunction(hotel)) {
                filteredHotels.add(hotel);
            }
        }
        return filteredHotels;
    }

}
