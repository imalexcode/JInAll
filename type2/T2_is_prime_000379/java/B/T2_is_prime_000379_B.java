public class T2_is_prime_000379_B {
    public static boolean ehPrimo2(int n_RswePS) {
        if (n_RswePS <= 1) return false;
        for (int i = 2; i * i <= n_RswePS; i++) {
            if (n_RswePS % i == 0) return false;
        }
        return true;
    }
}
