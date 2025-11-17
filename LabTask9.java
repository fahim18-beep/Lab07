import java.util.Scanner;

public class LabTask9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        String text = input.nextLine();

        int first = text.indexOf('h');
        int last = text.lastIndexOf('h');

        String middle = text.substring(first + 1, last).replace('h', 'H');
        String result = text.substring(0, first + 1) + middle + text.substring(last);
        System.out.println("Correct Answer: " + result);
    }
}
