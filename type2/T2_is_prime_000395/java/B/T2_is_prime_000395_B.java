public class T2_is_prime_000395_B {
    public static boolean ehPrimo2(int n_jocYFW) {
        if (n_jocYFW <= 1) return false;
        for (int i = 2; i * i <= n_jocYFW; i++) {
            if (n_jocYFW % i == 0) return false;
        }
        return true;
    }
}
