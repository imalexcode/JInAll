public class T2_is_prime_000563_B {
    public static boolean ehPrimo(int n_GDxtCJ) {
        if (n_GDxtCJ <= 1) return false;
        for (int i = 2; i * i <= n_GDxtCJ; i++) {
            if (n_GDxtCJ % i == 0) return false;
        }
        return true;
    }
}
