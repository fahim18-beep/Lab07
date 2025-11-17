import java.util.Scanner;

public class LabTask8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        String text = input.nextLine();

        int first = text.indexOf('h');
        int last = text.lastIndexOf('h');

        String result = text.substring(0, first) + text.substring(last + 1);
        System.out.println("Correct Answer: " + result);
    }
}
