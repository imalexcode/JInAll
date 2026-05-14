public class T2_is_prime_000715_B {
    public static boolean ehPrimo(int n_iFfxnA) {
        if (n_iFfxnA <= 1) return false;
        for (int i = 2; i * i <= n_iFfxnA; i++) {
            if (n_iFfxnA % i == 0) return false;
        }
        return true;
    }
}
