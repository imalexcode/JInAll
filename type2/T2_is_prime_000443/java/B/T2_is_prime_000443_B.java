public class T2_is_prime_000443_B {
    public static boolean ehPrimo2(int n_WdMDRm) {
        if (n_WdMDRm <= 1) return false;
        for (int i = 2; i * i <= n_WdMDRm; i++) {
            if (n_WdMDRm % i == 0) return false;
        }
        return true;
    }
}
