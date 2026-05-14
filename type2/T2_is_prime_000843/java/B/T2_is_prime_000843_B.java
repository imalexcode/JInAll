public class T2_is_prime_000843_B {
    public static boolean ehPrimo2(int n_fbaKGL) {
        if (n_fbaKGL <= 1) return false;
        for (int i = 2; i * i <= n_fbaKGL; i++) {
            if (n_fbaKGL % i == 0) return false;
        }
        return true;
    }
}
