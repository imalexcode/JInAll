public class T2_is_prime_000807_B {
    public static boolean ehPrimo2(int n_xoXTTv) {
        if (n_xoXTTv <= 1) return false;
        for (int i = 2; i * i <= n_xoXTTv; i++) {
            if (n_xoXTTv % i == 0) return false;
        }
        return true;
    }
}
