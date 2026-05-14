public class T2_is_prime_000011_B {
    public static boolean ehPrimo2(int n_lAoBoJ) {
        if (n_lAoBoJ <= 1) return false;
        for (int i = 2; i * i <= n_lAoBoJ; i++) {
            if (n_lAoBoJ % i == 0) return false;
        }
        return true;
    }
}
