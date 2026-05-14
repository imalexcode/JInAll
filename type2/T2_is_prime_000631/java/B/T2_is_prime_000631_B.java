public class T2_is_prime_000631_B {
    public static boolean ehPrimo2(int n_IShTDH) {
        if (n_IShTDH <= 1) return false;
        for (int i = 2; i * i <= n_IShTDH; i++) {
            if (n_IShTDH % i == 0) return false;
        }
        return true;
    }
}
