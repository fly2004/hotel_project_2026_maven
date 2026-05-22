package items;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import cli.Inputoutput;
import cli.Item;

public class DateAfterBeforeItem implements Item {
	Inputoutput inOut;
	String format;
	List<String> ops = new ArrayList<>();

	public DateAfterBeforeItem(Inputoutput inOut, String format) {
		
		this.inOut = inOut;
		this.format = format;
		this.ops.addAll(Arrays.asList("after", "before"));
	}

	@Override
	public String displayName() {

		return "Calculate date after or before";
	}

	@Override
	public void perform() {
		LocalDate initDate = inOut.inputDate("Enter initial date in format", format);
		if (initDate == null)
			return;
		Long days = inOut.inputLong("Enter number of days");
		if (days == null)
			return;
		String op = inOut.inputString("Enter operation", ops);
		if (op == null)
			return;
		inOut.outputlLine(op.equals("after") ? initDate.plusDays(days) : initDate.minusDays(days));

	}

}
