public class T2_is_prime_000063_B {
    public static boolean ehPrimo2(int n_UNDvNA) {
        if (n_UNDvNA <= 1) return false;
        for (int i = 2; i * i <= n_UNDvNA; i++) {
            if (n_UNDvNA % i == 0) return false;
        }
        return true;
    }
}
