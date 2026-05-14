public class T2_is_prime_000703_B {
    public static boolean ehPrimo2(int n_QTfjTW) {
        if (n_QTfjTW <= 1) return false;
        for (int i = 2; i * i <= n_QTfjTW; i++) {
            if (n_QTfjTW % i == 0) return false;
        }
        return true;
    }
}
