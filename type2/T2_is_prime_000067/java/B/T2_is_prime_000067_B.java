public class T2_is_prime_000067_B {
    public static boolean ehPrimo2(int n_GNhXJO) {
        if (n_GNhXJO <= 1) return false;
        for (int i = 2; i * i <= n_GNhXJO; i++) {
            if (n_GNhXJO % i == 0) return false;
        }
        return true;
    }
}
