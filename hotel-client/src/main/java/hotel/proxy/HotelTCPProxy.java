package hotel.proxy;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import hotel.api.APIConstants;
import hotel.interfaces.IHotelAnalyticsService;
import hotel.interfaces.IHotelService;
import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;
import telran.net.client.TCPClientJava;


public class HotelTCPProxy extends TCPClientJava implements IHotelService, IHotelAnalyticsService, APIConstants {
    public HotelTCPProxy(String hostname, int port) throws Exception {
        super(hostname, port);
    }

    @Override
    public void addRoomType(RoomType roomType) {
        sendRequest(ADD_ROOM_TYPE, roomType);
    }

    @Override
    public void addRoom(Room room) {
        sendRequest(ADD_ROOM, room);
    }

    @Override
    public void addGuest(Guest guest) {
        sendRequest(ADD_GUEST, guest);
    }

    @Override
    public void addBooking(Booking booking) {
        sendRequest(ADD_BOOKING, booking);
    }

    @Override
    public Booking createBooking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        return sendRequest(CREATE_BOOKING, new Object[]{guest, room, checkIn, checkOut});
    }

    @Override
    public boolean cancelBooking(int bookingId) {
        return sendRequest(CANCEL_BOOKING, bookingId);
    }

    @Override
    public boolean removeRoom(int roomNumber) {
        return sendRequest(REMOVE_ROOM, roomNumber);
    }

    @Override
    public boolean removeRoomType(String roomTypeName) {
        return sendRequest(REMOVE_ROOM_TYPE, roomTypeName);
    }

    @Override
    public boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        return sendRequest(IS_ROOM_AVAILABLE, new Object[]{room, checkIn, checkOut});
    }

    @Override
    public Room findRoomByNumber(int roomNumber) {
        return sendRequest(GET_ROOM, roomNumber);
    }

    @Override
    public RoomType findRoomTypeByName(String roomTypeName) {
        return sendRequest(GET_ROOM_TYPE, roomTypeName);
    }

    @Override
    public Guest findGuestById(int guestId) {
        return sendRequest(GET_GUEST, guestId);
    }

    @Override
    public Booking findBookingById(int bookingId) {
        return sendRequest(GET_BOOKING, bookingId);
    }

    @Override
    public void rebuildBookingsByCheckInDate() {
        sendRequest(REBUILD_BOOKINGS_BY_CHECK_IN, null);
    }

    @Override
    public Map<String, RoomType> getRoomTypes() {
        return sendRequest(GET_ROOM_TYPES, null);
    }

    @Override
    public Map<Integer, Room> getRooms() {
        return sendRequest(GET_ROOMS, null);
    }

    @Override
    public Map<Integer, Guest> getGuests() {
        return sendRequest(GET_GUESTS, null);
    }

    @Override
    public Map<Integer, Booking> getBookings() {
        return sendRequest(GET_BOOKINGS, null);
    }

    @Override
    public Map<LocalDate, List<Booking>> getBookingsCheckInDate() {
        return sendRequest(GET_BOOKINGS_CHECK_IN_INDEX, null);
    }

    @Override
    public List<Booking> getBookingsStartOn(LocalDate checkInDate) {
        return sendRequest(GET_BOOKINGS_BY_CHECK_IN, checkInDate);
    }

    @Override
    public List<Booking> getBookingsByGuestsId(int guestId) {
        return sendRequest(GET_GUEST_BOOKINGS, guestId);
    }

    @Override
    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        return sendRequest(GET_AVAILABLE_ROOMS, new LocalDate[]{checkIn, checkOut});
    }

    @Override
    public boolean removeGuest(int guestId) {
        return sendRequest(REMOVE_GUEST, guestId);
    }

    @Override
    public int getTotalBookings(Map<Integer, Booking> bookings) {
        return sendRequest(GET_TOTAL_BOOKINGS, null);
    }

    @Override
    public double getAverageBookingPrice(Map<Integer, Booking> bookings) {
        return sendRequest(GET_AVERAGE_BOOKING_PRICE, null);
    }

    @Override
    public List<String> getMostPopularRoomTypes(Map<Integer, Booking> bookings) {
        return sendRequest(GET_MOST_POPULAR_ROOM_TYPES, null);
    }

    @Override
    public long getAvailableRoomsCount(Map<Integer, Room> rooms, Map<Integer, Booking> bookings, LocalDate date) {
        return sendRequest(GET_AVAILABLE_ROOMS_COUNT, date);
    }

    @Override
    public long getOccupiedRoomsCount(Map<Integer, Room> rooms, Map<Integer, Booking> bookings, LocalDate date) {
        return sendRequest(GET_OCCUPIED_ROOMS_COUNT, date);
    }

    @Override
    public List<String> getMostPopularRoomTypesForAgeRange(Map<Integer, Booking> bookings, int minAge, int maxAge) {
        return sendRequest(GET_MOST_POPULAR_ROOM_TYPES_FOR_AGE_RANGE, new Integer[]{minAge, maxAge});
    }

    public boolean saveData() {
        return sendRequest(SAVE_DATA, null);
    }
}
