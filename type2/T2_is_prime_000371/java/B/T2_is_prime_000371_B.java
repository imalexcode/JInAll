public class T2_is_prime_000371_B {
    public static boolean ehPrimo2(int n_fOAuNU) {
        if (n_fOAuNU <= 1) return false;
        for (int i = 2; i * i <= n_fOAuNU; i++) {
            if (n_fOAuNU % i == 0) return false;
        }
        return true;
    }
}
