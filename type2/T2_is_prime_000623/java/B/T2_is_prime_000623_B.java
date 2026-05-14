public class T2_is_prime_000623_B {
    public static boolean ehPrimo2(int n_NDstDU) {
        if (n_NDstDU <= 1) return false;
        for (int i = 2; i * i <= n_NDstDU; i++) {
            if (n_NDstDU % i == 0) return false;
        }
        return true;
    }
}
