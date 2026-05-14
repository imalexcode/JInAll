public class T2_is_prime_000719_B {
    public static boolean ehPrimo(int n_lQENhh) {
        if (n_lQENhh <= 1) return false;
        for (int i = 2; i * i <= n_lQENhh; i++) {
            if (n_lQENhh % i == 0) return false;
        }
        return true;
    }
}
