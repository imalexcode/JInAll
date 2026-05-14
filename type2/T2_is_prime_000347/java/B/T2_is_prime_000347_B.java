public class T2_is_prime_000347_B {
    public static boolean ehPrimo2(int n_NykYSg) {
        if (n_NykYSg <= 1) return false;
        for (int i = 2; i * i <= n_NykYSg; i++) {
            if (n_NykYSg % i == 0) return false;
        }
        return true;
    }
}
