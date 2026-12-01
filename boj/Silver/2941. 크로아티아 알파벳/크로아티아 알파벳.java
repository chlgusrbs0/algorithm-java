import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;
        String s = sc.next();
        for (int i = 0; i < s.length(); i++) {
            if (i >= 2 && s.charAt(i) == '=' && s.charAt(i - 2) == 'd' && s.charAt(i - 1) == 'z') {
                count--;
                continue;
            }
            else if (s.charAt(i) == '=' || s.charAt(i) == '-') {
                continue;

            }
            else if (i >= 1 && (s.charAt(i - 1) == 'l' || s.charAt(i - 1) == 'n') && s.charAt(i) == 'j') {
                continue;
            }
            count++;
        }
        System.out.println(count);
    }
}