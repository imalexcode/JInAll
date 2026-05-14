public class T2_is_prime_000727_B {
    public static boolean ehPrimo2(int n_dLergE) {
        if (n_dLergE <= 1) return false;
        for (int i = 2; i * i <= n_dLergE; i++) {
            if (n_dLergE % i == 0) return false;
        }
        return true;
    }
}
