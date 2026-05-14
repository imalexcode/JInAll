public class T2_is_prime_000619_B {
    public static boolean ehPrimo2(int n_qJgmQT) {
        if (n_qJgmQT <= 1) return false;
        for (int i = 2; i * i <= n_qJgmQT; i++) {
            if (n_qJgmQT % i == 0) return false;
        }
        return true;
    }
}
