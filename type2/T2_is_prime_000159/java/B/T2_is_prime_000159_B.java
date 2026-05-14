public class T2_is_prime_000159_B {
    public static boolean ehPrimo2(int n_RVHOFr) {
        if (n_RVHOFr <= 1) return false;
        for (int i = 2; i * i <= n_RVHOFr; i++) {
            if (n_RVHOFr % i == 0) return false;
        }
        return true;
    }
}
