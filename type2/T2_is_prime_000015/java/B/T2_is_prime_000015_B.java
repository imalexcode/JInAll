public class T2_is_prime_000015_B {
    public static boolean ehPrimo2(int n_HHrHnW) {
        if (n_HHrHnW <= 1) return false;
        for (int i = 2; i * i <= n_HHrHnW; i++) {
            if (n_HHrHnW % i == 0) return false;
        }
        return true;
    }
}
