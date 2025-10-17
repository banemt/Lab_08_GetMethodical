import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //getNonZeroLenString
        String name = SafeInput.getNonZeroLenString(input, "Enter your name");
        System.out.println("\nYour name is: " + name);

        //getInt
        int number = SafeInput.getInt(input, "Enter a number");
        System.out.println("Your number is: " + number);

        //getDouble
        double price = SafeInput.getDouble(input, "Enter the price of your favorite candy");
        System.out.println("The price of your identified candy is: " + price);

        //getRangedInt
        int intRanged = SafeInput.getRangeInt(input, "Enter a number between the range",1, 20);
        System.out.println("The number you picked was: " + intRanged);

        //getRangedDouble
        double doubleRanged = SafeInput.getRangedDouble(input, "Enter a number between the range",0.50, 2.50);
        System.out.println("The number you picked was: " + doubleRanged);

        //getYNConfirm
        boolean yesOrNo = SafeInput.getYNConfirm(input, "Enter Yes or No");
        System.out.println("You answered: " + yesOrNo);

        //getRegExString
        String fakeSSN = SafeInput.getRegExString(input,"Enter a fake SSN number [XXX-XX-XXXX] : ", "\\d{3}-\\d{2}-\\d{4}");
        System.out.println("The fake SSN number is: " + fakeSSN);
    }
}

