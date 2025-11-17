import java.util.Scanner;

public class LabTask3b {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a hex digit: ");
        String hex = input.next().toUpperCase();

        if (hex.matches("[0-9A-F]")) {
            int decimal = Integer.parseInt(hex, 16);
            String binary = Integer.toBinaryString(decimal);
            System.out.println("The binary value is " + binary);
        } else {
            System.out.println(hex + " is an invalid input");
        }
    }
}
