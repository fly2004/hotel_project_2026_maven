package hotel;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;

import cli.ConsoleInputOutput;
import cli.Inputoutput;
import cli.Item;
import cli.Menu;
import cli.SubmenuItem;

import hotel.interfaces.*;

import hotel.items.accountant.ShowAllStatisticsItem;
import hotel.items.accountant.ShowBookingsByCheckInItem;
import hotel.items.accountant.ShowMostPopularRoomForRangeAgeItem;
import hotel.items.accountant.ShowOccupancyForDateItem;
import hotel.items.guest.CancelMyBookingItem;
import hotel.items.guest.CreateBookingItem;
import hotel.items.guest.RegisterGuestItem;
import hotel.items.guest.ShowAvailableRoomsItem;
import hotel.items.guest.ShowMyBookingsItem;
import hotel.items.manager.AddGuestItem;
import hotel.items.manager.AddRoomItem;
import hotel.items.manager.AddRoomTypeItem;
import hotel.items.manager.RemoveBookingItem;
import hotel.items.manager.RemoveGuestItem;
import hotel.items.manager.RemoveRoomItem;
import hotel.items.manager.RemoveRoomTypeItem;
import hotel.items.manager.ShowBookingsItem;
import hotel.items.manager.ShowGuestsItem;
import hotel.items.manager.ShowRoomTypesItem;
import hotel.items.manager.ShowRoomsItem;
import hotel.menu.BackItem;
import hotel.menu.SaveAndExitItem;
import hotel.models.Booking;
import hotel.models.Guest;
import hotel.models.Room;
import hotel.models.RoomType;
import hotel.proxy.HotelTCPProxy;


public class HotelApplClient {
	private static final String HOST = "localhost";
	private static final int PORT = 2050;
	private static final String DATE_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) {
		try {
			Inputoutput inOut = new ConsoleInputOutput();
			HotelTCPProxy proxy = new HotelTCPProxy(HOST, PORT);
			IHotelService hotelService = proxy;
			IHotelAnalyticsService analyticsService = proxy;
			

			HotelApplContext contex = new HotelApplContext(inOut, hotelService, analyticsService, DATE_FORMAT);

			Menu menu = new Menu(getMainMenuItems(contex), inOut);
			menu.runMenu();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static Item[] getMainMenuItems(HotelApplContext contex) {

		return new Item[] { new SubmenuItem("Guest", contex.getInOut(), getGuestItems(contex)),
				new SubmenuItem("Manager", contex.getInOut(), getManagerItems(contex)),
				new SubmenuItem("Accountant", contex.getInOut(), getAccountantItems(contex)),
				new SaveAndExitItem(contex) };
	}

	private static Item[] getAccountantItems(HotelApplContext contex) {

		return new Item[] { new ShowAllStatisticsItem(contex), new ShowBookingsByCheckInItem(contex),
				new ShowMostPopularRoomForRangeAgeItem(contex), new ShowOccupancyForDateItem(contex), new BackItem() };
	}

	private static Item[] getManagerItems(HotelApplContext contex) {

		return new Item[] { new AddGuestItem(contex), new AddRoomItem(contex), new AddRoomTypeItem(contex),
				new RemoveBookingItem(contex), new RemoveGuestItem(contex), new RemoveRoomItem(contex),
				new RemoveRoomTypeItem(contex), new ShowBookingsItem(contex), new ShowGuestsItem(contex),
				new ShowRoomsItem(contex), new ShowRoomTypesItem(contex), new BackItem() };
	}

	private static Item[] getGuestItems(HotelApplContext contex) {

		return new Item[] { new RegisterGuestItem(contex), new ShowAvailableRoomsItem(contex),
				new CreateBookingItem(contex), new CancelMyBookingItem(contex), new ShowMyBookingsItem(contex),
				new BackItem()

		};
	}

	
}