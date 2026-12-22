
import java.util.Scanner;

public class String_replace {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = str.replace('a', 'e');

        System.out.println("After replace: " + result);

        sc.close();
    }
}

