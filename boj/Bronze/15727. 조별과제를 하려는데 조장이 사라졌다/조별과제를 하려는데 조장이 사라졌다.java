import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int L = sc.nextInt();
        int c = 0;
        while(true) {
            if (L <= 0) {
                break;
            }
            L -= 5;
            c++;
        }
        System.out.println(c);
    }
}