public class T2_is_prime_000319_B {
    public static boolean ehPrimo2(int n_PSIpIf) {
        if (n_PSIpIf <= 1) return false;
        for (int i = 2; i * i <= n_PSIpIf; i++) {
            if (n_PSIpIf % i == 0) return false;
        }
        return true;
    }
}
