public class T2_is_prime_000455_B {
    public static boolean ehPrimo(int n_gYXHLZ) {
        if (n_gYXHLZ <= 1) return false;
        for (int i = 2; i * i <= n_gYXHLZ; i++) {
            if (n_gYXHLZ % i == 0) return false;
        }
        return true;
    }
}
