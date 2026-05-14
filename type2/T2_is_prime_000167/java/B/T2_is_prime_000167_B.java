public class T2_is_prime_000167_B {
    public static boolean ehPrimo2(int n_mIptPm) {
        if (n_mIptPm <= 1) return false;
        for (int i = 2; i * i <= n_mIptPm; i++) {
            if (n_mIptPm % i == 0) return false;
        }
        return true;
    }
}
