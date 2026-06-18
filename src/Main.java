import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        int n, s, ans = 0, dxi, dyi, xi, yi;

        while (t-- > 0) {
            n = scanner.nextInt();
            s = scanner.nextInt();

            for (int i = 0; i < n; i++) {
                dxi = scanner.nextInt();
                dyi = scanner.nextInt();
                xi = scanner.nextInt();
                yi = scanner.nextInt();

                if (dxi == dyi) {
                    if (xi == yi) ans++;
                } else {
                    if (xi + yi == s) ans++;
                }
            }

            System.out.println(ans);
            ans = 0;
        }

        scanner.close();
    }
}