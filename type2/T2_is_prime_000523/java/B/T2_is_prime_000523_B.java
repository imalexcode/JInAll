public class T2_is_prime_000523_B {
    public static boolean ehPrimo(int n_IRRwWz) {
        if (n_IRRwWz <= 1) return false;
        for (int i = 2; i * i <= n_IRRwWz; i++) {
            if (n_IRRwWz % i == 0) return false;
        }
        return true;
    }
}
