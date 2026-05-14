public class T2_is_prime_000155_B {
    public static boolean ehPrimo2(int n_BSWNDO) {
        if (n_BSWNDO <= 1) return false;
        for (int i = 2; i * i <= n_BSWNDO; i++) {
            if (n_BSWNDO % i == 0) return false;
        }
        return true;
    }
}
