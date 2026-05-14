public class T2_is_prime_000527_B {
    public static boolean ehPrimo2(int n_DuxNSL) {
        if (n_DuxNSL <= 1) return false;
        for (int i = 2; i * i <= n_DuxNSL; i++) {
            if (n_DuxNSL % i == 0) return false;
        }
        return true;
    }
}
