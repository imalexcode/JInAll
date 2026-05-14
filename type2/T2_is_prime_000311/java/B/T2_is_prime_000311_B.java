public class T2_is_prime_000311_B {
    public static boolean ehPrimo2(int n_lcfjxI) {
        if (n_lcfjxI <= 1) return false;
        for (int i = 2; i * i <= n_lcfjxI; i++) {
            if (n_lcfjxI % i == 0) return false;
        }
        return true;
    }
}
