package hotel.api;

public interface APIConstants {

    // === IHotelService ===

    String ADD_ROOM_TYPE = "/room-type/add";
    String GET_ROOM_TYPE = "/room-type/get";
    String GET_ROOM_TYPES = "/room-types/get";
    String REMOVE_ROOM_TYPE = "/room-type/remove";

    String ADD_ROOM = "/room/add";
    String GET_ROOM = "/room/get";
    String GET_ROOMS = "/rooms/get";
    String REMOVE_ROOM = "/room/remove";
    String GET_AVAILABLE_ROOMS = "/rooms/available";
    String IS_ROOM_AVAILABLE = "/room/available";

    String ADD_GUEST = "/guest/add";
    String GET_GUEST = "/guest/get";
    String GET_GUESTS = "/guests/get";
    String REMOVE_GUEST = "/guest/remove";
    String GET_GUEST_BOOKINGS = "/guest/bookings";

    String ADD_BOOKING = "/booking/add";
    String CREATE_BOOKING = "/booking/create";
    String GET_BOOKING = "/booking/get";
    String GET_BOOKINGS = "/bookings/get";
    String CANCEL_BOOKING = "/booking/cancel";
    String REBUILD_BOOKINGS_BY_CHECK_IN = "/bookings/rebuild-check-in";
    String GET_BOOKINGS_BY_CHECK_IN = "/bookings/check-in";
    String GET_BOOKINGS_CHECK_IN_INDEX = "/bookings/check-in-index";


    // === IHotelAnalyticsService ===

    String GET_TOTAL_BOOKINGS = "/analytics/bookings/total";
    String GET_AVERAGE_BOOKING_PRICE = "/analytics/bookings/average-price";
    String GET_MOST_POPULAR_ROOM_TYPES = "/analytics/room-types/popular";
    String GET_AVAILABLE_ROOMS_COUNT = "/analytics/rooms/available-count";
    String GET_OCCUPIED_ROOMS_COUNT = "/analytics/rooms/occupied-count";
    String GET_MOST_POPULAR_ROOM_TYPES_FOR_AGE_RANGE = "/analytics/room-types/popular-by-age";


    // === System ===

    String SAVE_DATA = "/system/save";
}
