public class T2_is_prime_000755_B {
    public static boolean ehPrimo2(int n_aLNPqR) {
        if (n_aLNPqR <= 1) return false;
        for (int i = 2; i * i <= n_aLNPqR; i++) {
            if (n_aLNPqR % i == 0) return false;
        }
        return true;
    }
}
