package items;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import cli.Inputoutput;
import cli.Item;

public class DateBetweenItem implements Item {
    private final Inputoutput inOut;
    private final String format;

    public DateBetweenItem(Inputoutput inOut, String format) {
        this.inOut = inOut;
        this.format = format;
    }

    @Override
    public String displayName() {
        return "Calculate days between dates";
    }

    @Override
    public void perform() {
        LocalDate startDate = inOut.inputDate("Enter start date in format", format);
        if (startDate == null) {
            return;
        }

        LocalDate endDate = inOut.inputDate("Enter end date in format", format);
        if (endDate == null) {
            return;
        }

        if (endDate.isBefore(startDate)) {
            inOut.outputlLine("End date must not be before start date");
            return;
        }

        long days = ChronoUnit.DAYS.between(startDate, endDate);
        inOut.outputlLine("Days between dates: " + days);
    }
}