import java.util.Scanner;

public class String1lower {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = str.toLowerCase();

        System.out.println("Uppercase: " + result);

        sc.close();
    }
}
