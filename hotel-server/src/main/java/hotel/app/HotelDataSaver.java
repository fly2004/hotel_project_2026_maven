package hotel.app;

import java.io.IOException;

import hotel.interfaces.IBookingFileService;
import hotel.interfaces.IGuestFileService;

import hotel.interfaces.IHotelService;
import hotel.interfaces.IRoomFileService;
import hotel.interfaces.IRoomTypeFileService;

public class HotelDataSaver {
	private final IHotelService hotelService;
	
	private final IBookingFileService bookingFileService;
	private final IRoomFileService roomFileService;
	private final IRoomTypeFileService roomTypeFileService;
	private final IGuestFileService guestFileService;

	private final String roomTypesFile;
	private final String roomsFile;
	private final String bookingsFile;
	private final String guestsFile;
	public HotelDataSaver(IHotelService hotelService, 
			IBookingFileService bookingFileService,
			IRoomFileService roomFileService, 
			IRoomTypeFileService roomTypeFileService,
			IGuestFileService guestFileService, 
			String roomTypesFile, 
			String roomsFile, 
			String bookingsFile,
			String guestsFile) {
		super();
		this.hotelService = hotelService;
		this.bookingFileService = bookingFileService;
		this.roomFileService = roomFileService;
		this.roomTypeFileService = roomTypeFileService;
		this.guestFileService = guestFileService;
		this.roomTypesFile = roomTypesFile;
		this.roomsFile = roomsFile;
		this.bookingsFile = bookingsFile;
		this.guestsFile = guestsFile;
	}
	public void saveAll() throws IOException {
		roomTypeFileService.saveRoomTypes(hotelService.getRoomTypes(), roomTypesFile);
		roomFileService.saveRooms(hotelService.getRooms(), roomsFile);
		guestFileService.saveGuests(hotelService.getGuests(), guestsFile);
		bookingFileService.saveBookings(hotelService.getBookings(), bookingsFile);
	}
	
}
