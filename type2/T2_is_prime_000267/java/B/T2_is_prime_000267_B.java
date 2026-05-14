public class T2_is_prime_000267_B {
    public static boolean ehPrimo2(int n_OaktNZ) {
        if (n_OaktNZ <= 1) return false;
        for (int i = 2; i * i <= n_OaktNZ; i++) {
            if (n_OaktNZ % i == 0) return false;
        }
        return true;
    }
}
