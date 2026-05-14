public class T2_is_prime_000387_B {
    public static boolean ehPrimo2(int n_wjAnDj) {
        if (n_wjAnDj <= 1) return false;
        for (int i = 2; i * i <= n_wjAnDj; i++) {
            if (n_wjAnDj % i == 0) return false;
        }
        return true;
    }
}
