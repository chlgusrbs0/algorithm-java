import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 0;
        int count = 0;
        int n = sc.nextInt();
        while (true) {
            if (n == count) {
                break;
            }
            if (String.valueOf(i).contains("666")) {
                 count++;
            }
            i++;
        }
        System.out.println(i - 1);
    }
}