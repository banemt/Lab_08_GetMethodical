import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String ssn = SafeInput.getRegExString(in, "Enter a fake SSN [XXX-XX-XXXX] ", "^\\d{3}-\\d{2}-\\d{4}$");
        String ucMNumber = SafeInput.getRegExString(in, "Enter your UC Student M number (M12345) ", "^(M|m)\\d{5}$");


        String menuChoice = SafeInput.getRegExString(in, "Enter your menu choice [O/S/V/Q] ", "^[OoSsVvQq]$");

        System.out.println("\nSSN entered: " + ssn);
        System.out.println("UC Student M number entered: " + ucMNumber);
        System.out.println("Menu choice selected: " + menuChoice.toUpperCase());
    }
}