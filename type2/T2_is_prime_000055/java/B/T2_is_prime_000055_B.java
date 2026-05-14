public class T2_is_prime_000055_B {
    public static boolean ehPrimo2(int n_oavVku) {
        if (n_oavVku <= 1) return false;
        for (int i = 2; i * i <= n_oavVku; i++) {
            if (n_oavVku % i == 0) return false;
        }
        return true;
    }
}
