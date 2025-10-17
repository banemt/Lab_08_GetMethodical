import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangeInt(in, "Enter your birth year", 1950, 2025);
        int month = SafeInput.getRangeInt(in, "Enter your birth month", 1, 12);
        int maxDay = 31;
        switch (month) {

            case 1, 3, 5, 7, 8, 10, 12:
                maxDay = 31;
                break;
            case 4, 6, 9, 11:
                maxDay = 30;
                break;
            case 2:
                maxDay = 28;
                break;}

        int day = SafeInput.getRangeInt(in, "Enter your birth day", 1, maxDay);
        int hour = SafeInput.getRangeInt(in, "Enter your birth hour", 1, 24);
        int minute = SafeInput.getRangeInt(in, "Enter your birth minute", 1, 59);
        System.out.println("You were born on " + month + "/" + day + "/" + year + "");
        System.out.println("You were born at " +hour + ":" + minute + "");
    }
}