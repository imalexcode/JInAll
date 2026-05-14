public class T2_is_prime_000683_B {
    public static boolean ehPrimo2(int n_JSvrGS) {
        if (n_JSvrGS <= 1) return false;
        for (int i = 2; i * i <= n_JSvrGS; i++) {
            if (n_JSvrGS % i == 0) return false;
        }
        return true;
    }
}
