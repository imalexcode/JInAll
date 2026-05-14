public class T2_is_prime_000987_B {
    public static boolean ehPrimo2(int n_ZDqoXX) {
        if (n_ZDqoXX <= 1) return false;
        for (int i = 2; i * i <= n_ZDqoXX; i++) {
            if (n_ZDqoXX % i == 0) return false;
        }
        return true;
    }
}
