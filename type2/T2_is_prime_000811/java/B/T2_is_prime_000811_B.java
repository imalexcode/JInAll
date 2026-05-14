public class T2_is_prime_000811_B {
    public static boolean ehPrimo(int n_lQgGfe) {
        if (n_lQgGfe <= 1) return false;
        for (int i = 2; i * i <= n_lQgGfe; i++) {
            if (n_lQgGfe % i == 0) return false;
        }
        return true;
    }
}
