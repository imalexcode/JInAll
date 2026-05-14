public class T2_is_prime_000515_B {
    public static boolean ehPrimo2(int n_fQkiQD) {
        if (n_fQkiQD <= 1) return false;
        for (int i = 2; i * i <= n_fQkiQD; i++) {
            if (n_fQkiQD % i == 0) return false;
        }
        return true;
    }
}
