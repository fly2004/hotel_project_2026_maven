package cli;

public class SubmenuItem implements Item {
	String displayName;
	Inputoutput inOut;
	Item[] items;

	public SubmenuItem(String displayName, Inputoutput inOut, Item[] items) {
		super();
		this.displayName = displayName;
		this.inOut = inOut;
		this.items = items;
	}

	@Override
	public String displayName() {

		return displayName;
	}

	@Override
	public void perform() {
		Menu menu = new Menu(items, inOut);
		menu.runMenu();
	}

}
