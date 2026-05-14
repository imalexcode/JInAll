public class T2_is_prime_000223_B {
    public static boolean ehPrimo2(int n_aVkCXU) {
        if (n_aVkCXU <= 1) return false;
        for (int i = 2; i * i <= n_aVkCXU; i++) {
            if (n_aVkCXU % i == 0) return false;
        }
        return true;
    }
}
