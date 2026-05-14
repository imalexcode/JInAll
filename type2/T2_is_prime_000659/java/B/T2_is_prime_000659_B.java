public class T2_is_prime_000659_B {
    public static boolean ehPrimo2(int n_zBxpjg) {
        if (n_zBxpjg <= 1) return false;
        for (int i = 2; i * i <= n_zBxpjg; i++) {
            if (n_zBxpjg % i == 0) return false;
        }
        return true;
    }
}
