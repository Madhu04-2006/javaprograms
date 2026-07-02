import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        boolean negative = false;

        if (n < 0) {
            negative = true;
            n = -n;
        }

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        if (negative) {
            sum = -sum;
        }

        System.out.println(sum);

        sc.close();
    }
}