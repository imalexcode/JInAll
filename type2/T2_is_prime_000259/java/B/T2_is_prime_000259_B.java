public class T2_is_prime_000259_B {
    public static boolean ehPrimo2(int n_FrzguT) {
        if (n_FrzguT <= 1) return false;
        for (int i = 2; i * i <= n_FrzguT; i++) {
            if (n_FrzguT % i == 0) return false;
        }
        return true;
    }
}
