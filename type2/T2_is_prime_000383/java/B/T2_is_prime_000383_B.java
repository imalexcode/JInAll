public class T2_is_prime_000383_B {
    public static boolean ehPrimo2(int n_qmXtFq) {
        if (n_qmXtFq <= 1) return false;
        for (int i = 2; i * i <= n_qmXtFq; i++) {
            if (n_qmXtFq % i == 0) return false;
        }
        return true;
    }
}
