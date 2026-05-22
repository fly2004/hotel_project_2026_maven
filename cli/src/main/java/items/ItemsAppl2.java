package items;

import cli.*;

public class ItemsAppl2 {
	private static final String FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) {
		Inputoutput inOut = new ConsoleInputOutput();
		Item[] dateItems = { new DateAfterBeforeItem(inOut, FORMAT), 
				new DateBetweenItem(inOut, FORMAT) };
		Item[] numberItems = { new CalculatorItem(inOut) };
		Item[] mainItems = { new SubmenuItem("work wiht dates", inOut, dateItems),
				new SubmenuItem("work wiht numbers", inOut, numberItems), new ExitItem() };
		Menu menu = new Menu(mainItems, inOut);
		menu.runMenu();
	}
}
//new DateAfterBeforeItem(inOut, FORMAT),
//new DateBetweenItem(inOut, FORMAT),
//new CalculatorItem(inOut),