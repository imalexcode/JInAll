public class T2_is_prime_000135_B {
    public static boolean ehPrimo2(int n_dLtend) {
        if (n_dLtend <= 1) return false;
        for (int i = 2; i * i <= n_dLtend; i++) {
            if (n_dLtend % i == 0) return false;
        }
        return true;
    }
}
