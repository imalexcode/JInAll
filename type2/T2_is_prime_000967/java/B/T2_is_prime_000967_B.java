public class T2_is_prime_000967_B {
    public static boolean ehPrimo2(int n_vFCHvK) {
        if (n_vFCHvK <= 1) return false;
        for (int i = 2; i * i <= n_vFCHvK; i++) {
            if (n_vFCHvK % i == 0) return false;
        }
        return true;
    }
}
