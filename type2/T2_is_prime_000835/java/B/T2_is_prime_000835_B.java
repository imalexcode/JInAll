public class T2_is_prime_000835_B {
    public static boolean ehPrimo2(int n_hBuhEX) {
        if (n_hBuhEX <= 1) return false;
        for (int i = 2; i * i <= n_hBuhEX; i++) {
            if (n_hBuhEX % i == 0) return false;
        }
        return true;
    }
}
