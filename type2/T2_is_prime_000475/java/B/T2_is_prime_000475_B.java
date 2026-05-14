public class T2_is_prime_000475_B {
    public static boolean ehPrimo2(int n_NHzoOf) {
        if (n_NHzoOf <= 1) return false;
        for (int i = 2; i * i <= n_NHzoOf; i++) {
            if (n_NHzoOf % i == 0) return false;
        }
        return true;
    }
}
