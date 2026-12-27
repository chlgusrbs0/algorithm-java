import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        System.out.printf("%d %d", (int)(N * 0.78), (int)(N * 0.956));
    }
}