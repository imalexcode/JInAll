public class T2_is_prime_000023_B {
    public static boolean ehPrimo2(int n_qjuAlA) {
        if (n_qjuAlA <= 1) return false;
        for (int i = 2; i * i <= n_qjuAlA; i++) {
            if (n_qjuAlA % i == 0) return false;
        }
        return true;
    }
}
