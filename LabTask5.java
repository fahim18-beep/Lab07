import java.util.Scanner;

public class LabTask5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        String reverse = new StringBuilder(text).reverse().toString();

        if (text.equals(reverse))
            System.out.println(text + " is a palindrome");
        else
            System.out.println(text + " is not a palindrome");
    }
}
