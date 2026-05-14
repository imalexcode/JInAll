public class T2_is_prime_000359_B {
    public static boolean ehPrimo2(int n_mYeEwl) {
        if (n_mYeEwl <= 1) return false;
        for (int i = 2; i * i <= n_mYeEwl; i++) {
            if (n_mYeEwl % i == 0) return false;
        }
        return true;
    }
}
