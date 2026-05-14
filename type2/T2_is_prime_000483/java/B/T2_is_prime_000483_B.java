public class T2_is_prime_000483_B {
    public static boolean ehPrimo2(int n_WIQDRf) {
        if (n_WIQDRf <= 1) return false;
        for (int i = 2; i * i <= n_WIQDRf; i++) {
            if (n_WIQDRf % i == 0) return false;
        }
        return true;
    }
}
