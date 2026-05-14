public class T2_is_prime_000427_B {
    public static boolean ehPrimo(int n_UjBdzC) {
        if (n_UjBdzC <= 1) return false;
        for (int i = 2; i * i <= n_UjBdzC; i++) {
            if (n_UjBdzC % i == 0) return false;
        }
        return true;
    }
}
