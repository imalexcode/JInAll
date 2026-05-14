public class T2_is_prime_000003_B {
    public static boolean ehPrimo2(int n_PSAtPp) {
        if (n_PSAtPp <= 1) return false;
        for (int i = 2; i * i <= n_PSAtPp; i++) {
            if (n_PSAtPp % i == 0) return false;
        }
        return true;
    }
}
