public class T2_is_prime_000203_B {
    public static boolean ehPrimo(int n_iOHJJz) {
        if (n_iOHJJz <= 1) return false;
        for (int i = 2; i * i <= n_iOHJJz; i++) {
            if (n_iOHJJz % i == 0) return false;
        }
        return true;
    }
}
