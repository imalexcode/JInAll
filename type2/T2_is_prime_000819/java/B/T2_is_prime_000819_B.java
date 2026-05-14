public class T2_is_prime_000819_B {
    public static boolean ehPrimo2(int n_cRWOFg) {
        if (n_cRWOFg <= 1) return false;
        for (int i = 2; i * i <= n_cRWOFg; i++) {
            if (n_cRWOFg % i == 0) return false;
        }
        return true;
    }
}
