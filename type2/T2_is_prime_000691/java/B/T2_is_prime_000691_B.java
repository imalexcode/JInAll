public class T2_is_prime_000691_B {
    public static boolean ehPrimo2(int n_GsKnsg) {
        if (n_GsKnsg <= 1) return false;
        for (int i = 2; i * i <= n_GsKnsg; i++) {
            if (n_GsKnsg % i == 0) return false;
        }
        return true;
    }
}
