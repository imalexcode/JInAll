public class T2_is_prime_000307_B {
    public static boolean ehPrimo2(int n_QEQXba) {
        if (n_QEQXba <= 1) return false;
        for (int i = 2; i * i <= n_QEQXba; i++) {
            if (n_QEQXba % i == 0) return false;
        }
        return true;
    }
}
