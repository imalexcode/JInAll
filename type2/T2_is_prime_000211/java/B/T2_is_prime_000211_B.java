public class T2_is_prime_000211_B {
    public static boolean ehPrimo2(int n_HWqENt) {
        if (n_HWqENt <= 1) return false;
        for (int i = 2; i * i <= n_HWqENt; i++) {
            if (n_HWqENt % i == 0) return false;
        }
        return true;
    }
}
