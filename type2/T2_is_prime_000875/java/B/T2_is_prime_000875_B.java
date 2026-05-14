public class T2_is_prime_000875_B {
    public static boolean ehPrimo2(int n_JJQnyx) {
        if (n_JJQnyx <= 1) return false;
        for (int i = 2; i * i <= n_JJQnyx; i++) {
            if (n_JJQnyx % i == 0) return false;
        }
        return true;
    }
}
