public class T3_is_prime_000047_B {
    public static boolean ehPrimo(int n) {
        if (n <= 1) return false;
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
