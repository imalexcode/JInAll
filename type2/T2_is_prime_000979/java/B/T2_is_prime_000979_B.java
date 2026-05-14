public class T2_is_prime_000979_B {
    public static boolean ehPrimo2(int n_nosSLt) {
        if (n_nosSLt <= 1) return false;
        for (int i = 2; i * i <= n_nosSLt; i++) {
            if (n_nosSLt % i == 0) return false;
        }
        return true;
    }
}
