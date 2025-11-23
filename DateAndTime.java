import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Scanner;

public class DateAndTime
{
    private final int startTime;
    private final int endTime;
    private final int day;
    private final int month;
    private final int year;

    private DateAndTime(int startTime, int endTime, int day, int month, int year) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public static DateAndTime getDayAndTime()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the start time");
        int startTime = scanner.nextInt();
        System.out.println("please enter the end time");
        int endTime = scanner.nextInt();
        System.out.println("please enter the day");
        int day = scanner.nextInt();
        System.out.println("please enter the month");
        int month = scanner.nextInt();
        System.out.println("please enter the year");
        int year = scanner.nextInt();
        return new DateAndTime(startTime, endTime, day, month, year);
    }
    public static DateAndTime getDateAndTimeFromFile(String dateAndTime)
    {
        String[]split = dateAndTime.split(":");
        DateAndTime dateAndTime1 = new DateAndTime(Integer.parseInt(split[0]),
                Integer.parseInt(split[1]),
                Integer.parseInt(split[2]),
                Integer.parseInt(split[3]),
                Integer.parseInt(split[4]));
        return dateAndTime1;
    }

    public boolean comesBefore(Date date)
    {
        /**
         * this work could be done with java.util.date too
         * but i implemented it this way :)
         */
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        int year = localDate.getYear();
        int month = localDate.getMonthValue();
        int day = localDate.getDayOfYear();
        if(year < this.year)
            return true;
        else if(year > this.year)
            return false;
        else
        {
            if(month < this.month)
                return true;
            else if(month > this.month)
                return false;
            else
            {
                return day < this.day;
            }
        }
    }

    public int getDay()
    {
        return day + month * 30 + year * 365;
        /**
         * assuming no kabise year
         */
    }
}
