package hotel.menu;

import java.io.Closeable;
import java.io.IOException;

import hotel.HotelApplContext;
import hotel.items.HotelItem;
import hotel.proxy.HotelTCPProxy;

public class SaveAndExitItem extends HotelItem{

	public SaveAndExitItem(HotelApplContext context) {
		super(context);
	
	}

	@Override
	public String displayName() {
		
		return "Save, close connection and exit";
	}

	@Override
	public void perform() {
		try {
			((HotelTCPProxy)hotelService).saveData();
			inOut.outputlLine("Data saved successfully");
		} catch (Exception e) {
			
			inOut.outputlLine("Failed to save data: "+ e.getMessage());
		}finally {
			try {
				((Closeable) hotelService).close();
				inOut.outputlLine("Connection closed");
			} catch (IOException e) {
				inOut.outputlLine( e.getMessage());
				
			}
		}
		
	}

	@Override
	public boolean isExit() {
		
		return true;
	}
}
