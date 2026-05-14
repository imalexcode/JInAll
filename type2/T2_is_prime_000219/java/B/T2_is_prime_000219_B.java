public class T2_is_prime_000219_B {
    public static boolean ehPrimo2(int n_ElpeMH) {
        if (n_ElpeMH <= 1) return false;
        for (int i = 2; i * i <= n_ElpeMH; i++) {
            if (n_ElpeMH % i == 0) return false;
        }
        return true;
    }
}
