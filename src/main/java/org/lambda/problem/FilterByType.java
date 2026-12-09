package org.lambda.problem;

public class FilterByType implements FilteringCondition {
    @Override
    public boolean someFilteringFunction(Hotel hotel) {
        return hotel.getHotelType().equals(Hotel.HotelType.BUDGET);
    }
}
