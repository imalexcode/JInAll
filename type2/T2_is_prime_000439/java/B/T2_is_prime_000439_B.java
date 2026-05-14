public class T2_is_prime_000439_B {
    public static boolean ehPrimo2(int n_oxmSlS) {
        if (n_oxmSlS <= 1) return false;
        for (int i = 2; i * i <= n_oxmSlS; i++) {
            if (n_oxmSlS % i == 0) return false;
        }
        return true;
    }
}
