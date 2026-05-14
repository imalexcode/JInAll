public class T2_is_prime_000415_B {
    public static boolean ehPrimo2(int n_ygIsVq) {
        if (n_ygIsVq <= 1) return false;
        for (int i = 2; i * i <= n_ygIsVq; i++) {
            if (n_ygIsVq % i == 0) return false;
        }
        return true;
    }
}
