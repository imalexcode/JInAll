public class T2_is_prime_000983_B {
    public static boolean ehPrimo2(int n_CFqsQH) {
        if (n_CFqsQH <= 1) return false;
        for (int i = 2; i * i <= n_CFqsQH; i++) {
            if (n_CFqsQH % i == 0) return false;
        }
        return true;
    }
}
