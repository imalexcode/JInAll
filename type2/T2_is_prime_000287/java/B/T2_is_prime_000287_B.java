public class T2_is_prime_000287_B {
    public static boolean ehPrimo2(int n_zPyKuB) {
        if (n_zPyKuB <= 1) return false;
        for (int i = 2; i * i <= n_zPyKuB; i++) {
            if (n_zPyKuB % i == 0) return false;
        }
        return true;
    }
}
