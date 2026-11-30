import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.nextInt() * 100 >= sc.nextInt()) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}