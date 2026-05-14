public class T2_is_prime_000343_B {
    public static boolean ehPrimo2(int n_paWVCR) {
        if (n_paWVCR <= 1) return false;
        for (int i = 2; i * i <= n_paWVCR; i++) {
            if (n_paWVCR % i == 0) return false;
        }
        return true;
    }
}
