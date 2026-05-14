public class T2_is_prime_000847_B {
    public static boolean ehPrimo2(int n_PMnFUZ) {
        if (n_PMnFUZ <= 1) return false;
        for (int i = 2; i * i <= n_PMnFUZ; i++) {
            if (n_PMnFUZ % i == 0) return false;
        }
        return true;
    }
}
