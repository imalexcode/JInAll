public class T2_is_prime_000711_B {
    public static boolean ehPrimo2(int n_JjJTpF) {
        if (n_JjJTpF <= 1) return false;
        for (int i = 2; i * i <= n_JjJTpF; i++) {
            if (n_JjJTpF % i == 0) return false;
        }
        return true;
    }
}
