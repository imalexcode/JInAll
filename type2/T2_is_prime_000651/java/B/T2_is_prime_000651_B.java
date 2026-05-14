public class T2_is_prime_000651_B {
    public static boolean ehPrimo(int n_ZimhpM) {
        if (n_ZimhpM <= 1) return false;
        for (int i = 2; i * i <= n_ZimhpM; i++) {
            if (n_ZimhpM % i == 0) return false;
        }
        return true;
    }
}
