package items;

import cli.*;

public class ItemsAppl {
	private static final String FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) {
		Inputoutput inOut = new ConsoleInputOutput();
		Item[] items = { new DateAfterBeforeItem(inOut, FORMAT),
                new DateBetweenItem(inOut, FORMAT),
                new CalculatorItem(inOut),
                new ExitItem()};
		Menu menu = new Menu(items, inOut);
		menu.runMenu();
	}
}
