public class T2_is_prime_000891_B {
    public static boolean ehPrimo2(int n_lCReix) {
        if (n_lCReix <= 1) return false;
        for (int i = 2; i * i <= n_lCReix; i++) {
            if (n_lCReix % i == 0) return false;
        }
        return true;
    }
}
