public class T2_is_prime_000315_B {
    public static boolean ehPrimo2(int n_GAWMUe) {
        if (n_GAWMUe <= 1) return false;
        for (int i = 2; i * i <= n_GAWMUe; i++) {
            if (n_GAWMUe % i == 0) return false;
        }
        return true;
    }
}
