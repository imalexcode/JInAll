public class T2_is_prime_000795_B {
    public static boolean ehPrimo2(int n_SCzSey) {
        if (n_SCzSey <= 1) return false;
        for (int i = 2; i * i <= n_SCzSey; i++) {
            if (n_SCzSey % i == 0) return false;
        }
        return true;
    }
}
