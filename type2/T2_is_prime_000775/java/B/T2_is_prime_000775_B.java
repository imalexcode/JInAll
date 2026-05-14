public class T2_is_prime_000775_B {
    public static boolean ehPrimo2(int n_RHumeY) {
        if (n_RHumeY <= 1) return false;
        for (int i = 2; i * i <= n_RHumeY; i++) {
            if (n_RHumeY % i == 0) return false;
        }
        return true;
    }
}
