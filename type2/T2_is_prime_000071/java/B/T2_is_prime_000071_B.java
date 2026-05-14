public class T2_is_prime_000071_B {
    public static boolean ehPrimo2(int n_iwxRLD) {
        if (n_iwxRLD <= 1) return false;
        for (int i = 2; i * i <= n_iwxRLD; i++) {
            if (n_iwxRLD % i == 0) return false;
        }
        return true;
    }
}
