public class T2_is_prime_000291_B {
    public static boolean ehPrimo2(int n_tzsqpq) {
        if (n_tzsqpq <= 1) return false;
        for (int i = 2; i * i <= n_tzsqpq; i++) {
            if (n_tzsqpq % i == 0) return false;
        }
        return true;
    }
}
