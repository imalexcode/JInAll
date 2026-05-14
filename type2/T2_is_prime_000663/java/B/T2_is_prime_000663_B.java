public class T2_is_prime_000663_B {
    public static boolean ehPrimo(int n_IPmzku) {
        if (n_IPmzku <= 1) return false;
        for (int i = 2; i * i <= n_IPmzku; i++) {
            if (n_IPmzku % i == 0) return false;
        }
        return true;
    }
}
