public class T2_is_prime_000707_B {
    public static boolean ehPrimo2(int n_GCosPq) {
        if (n_GCosPq <= 1) return false;
        for (int i = 2; i * i <= n_GCosPq; i++) {
            if (n_GCosPq % i == 0) return false;
        }
        return true;
    }
}
