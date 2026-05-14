public class T2_is_prime_000639_B {
    public static boolean ehPrimo2(int n_CseCdL) {
        if (n_CseCdL <= 1) return false;
        for (int i = 2; i * i <= n_CseCdL; i++) {
            if (n_CseCdL % i == 0) return false;
        }
        return true;
    }
}
