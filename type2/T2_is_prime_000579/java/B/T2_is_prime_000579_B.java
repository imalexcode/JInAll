public class T2_is_prime_000579_B {
    public static boolean ehPrimo2(int n_GgnSdW) {
        if (n_GgnSdW <= 1) return false;
        for (int i = 2; i * i <= n_GgnSdW; i++) {
            if (n_GgnSdW % i == 0) return false;
        }
        return true;
    }
}
