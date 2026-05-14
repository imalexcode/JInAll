public class T2_is_prime_000103_B {
    public static boolean ehPrimo2(int n_TYiete) {
        if (n_TYiete <= 1) return false;
        for (int i = 2; i * i <= n_TYiete; i++) {
            if (n_TYiete % i == 0) return false;
        }
        return true;
    }
}
