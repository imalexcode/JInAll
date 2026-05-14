public class T2_is_prime_000919_B {
    public static boolean ehPrimo2(int n_PoWsfb) {
        if (n_PoWsfb <= 1) return false;
        for (int i = 2; i * i <= n_PoWsfb; i++) {
            if (n_PoWsfb % i == 0) return false;
        }
        return true;
    }
}
