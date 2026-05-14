public class T2_is_prime_000043_B {
    public static boolean ehPrimo2(int n_ghNLLI) {
        if (n_ghNLLI <= 1) return false;
        for (int i = 2; i * i <= n_ghNLLI; i++) {
            if (n_ghNLLI % i == 0) return false;
        }
        return true;
    }
}
