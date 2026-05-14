public class T2_is_prime_000571_B {
    public static boolean ehPrimo2(int n_YqoJWA) {
        if (n_YqoJWA <= 1) return false;
        for (int i = 2; i * i <= n_YqoJWA; i++) {
            if (n_YqoJWA % i == 0) return false;
        }
        return true;
    }
}
