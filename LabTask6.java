import java.util.Scanner;

public class LabTask6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        String text = input.nextLine();

        int spaceIndex = text.indexOf(' ');
        String first = text.substring(0, spaceIndex);
        String second = text.substring(spaceIndex + 1);

        System.out.println("Correct Answer: " + second + " " + first);
    }
}
