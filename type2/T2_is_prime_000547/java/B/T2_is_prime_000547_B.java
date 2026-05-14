public class T2_is_prime_000547_B {
    public static boolean ehPrimo2(int n_bOGVxN) {
        if (n_bOGVxN <= 1) return false;
        for (int i = 2; i * i <= n_bOGVxN; i++) {
            if (n_bOGVxN % i == 0) return false;
        }
        return true;
    }
}
