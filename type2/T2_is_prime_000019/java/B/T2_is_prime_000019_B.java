public class T2_is_prime_000019_B {
    public static boolean ehPrimo2(int n_bzSffG) {
        if (n_bzSffG <= 1) return false;
        for (int i = 2; i * i <= n_bzSffG; i++) {
            if (n_bzSffG % i == 0) return false;
        }
        return true;
    }
}
