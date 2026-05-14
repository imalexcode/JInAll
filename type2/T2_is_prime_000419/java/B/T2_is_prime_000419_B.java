public class T2_is_prime_000419_B {
    public static boolean ehPrimo2(int n_jLEAzI) {
        if (n_jLEAzI <= 1) return false;
        for (int i = 2; i * i <= n_jLEAzI; i++) {
            if (n_jLEAzI % i == 0) return false;
        }
        return true;
    }
}
