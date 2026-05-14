public class T2_is_prime_000815_B {
    public static boolean ehPrimo2(int n_wcaEIm) {
        if (n_wcaEIm <= 1) return false;
        for (int i = 2; i * i <= n_wcaEIm; i++) {
            if (n_wcaEIm % i == 0) return false;
        }
        return true;
    }
}
