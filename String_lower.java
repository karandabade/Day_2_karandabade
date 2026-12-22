
import java.util.Scanner;

public class String_lower {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = str.substring(0, 1).toLowerCase()
                       + str.substring(1).toUpperCase();

        System.out.println("Result: " + result);

        sc.close();
    }
}
