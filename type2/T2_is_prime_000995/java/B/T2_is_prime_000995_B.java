public class T2_is_prime_000995_B {
    public static boolean ehPrimo(int n_moCbPa) {
        if (n_moCbPa <= 1) return false;
        for (int i = 2; i * i <= n_moCbPa; i++) {
            if (n_moCbPa % i == 0) return false;
        }
        return true;
    }
}
