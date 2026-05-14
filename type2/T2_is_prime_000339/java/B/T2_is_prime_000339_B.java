public class T2_is_prime_000339_B {
    public static boolean ehPrimo2(int n_gmUjhw) {
        if (n_gmUjhw <= 1) return false;
        for (int i = 2; i * i <= n_gmUjhw; i++) {
            if (n_gmUjhw % i == 0) return false;
        }
        return true;
    }
}
