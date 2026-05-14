public class T2_is_prime_000879_B {
    public static boolean ehPrimo2(int n_LrLqGP) {
        if (n_LrLqGP <= 1) return false;
        for (int i = 2; i * i <= n_LrLqGP; i++) {
            if (n_LrLqGP % i == 0) return false;
        }
        return true;
    }
}
