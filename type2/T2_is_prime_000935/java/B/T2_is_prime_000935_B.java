public class T2_is_prime_000935_B {
    public static boolean ehPrimo2(int n_VIxgNX) {
        if (n_VIxgNX <= 1) return false;
        for (int i = 2; i * i <= n_VIxgNX; i++) {
            if (n_VIxgNX % i == 0) return false;
        }
        return true;
    }
}
