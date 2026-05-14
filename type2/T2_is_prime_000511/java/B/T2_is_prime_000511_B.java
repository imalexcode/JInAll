public class T2_is_prime_000511_B {
    public static boolean ehPrimo2(int n_EXiDaO) {
        if (n_EXiDaO <= 1) return false;
        for (int i = 2; i * i <= n_EXiDaO; i++) {
            if (n_EXiDaO % i == 0) return false;
        }
        return true;
    }
}
