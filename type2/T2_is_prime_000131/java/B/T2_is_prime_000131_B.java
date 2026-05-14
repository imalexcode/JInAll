public class T2_is_prime_000131_B {
    public static boolean ehPrimo2(int n_malcgQ) {
        if (n_malcgQ <= 1) return false;
        for (int i = 2; i * i <= n_malcgQ; i++) {
            if (n_malcgQ % i == 0) return false;
        }
        return true;
    }
}
