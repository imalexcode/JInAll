public class T2_is_prime_000971_B {
    public static boolean ehPrimo2(int n_wtHfmf) {
        if (n_wtHfmf <= 1) return false;
        for (int i = 2; i * i <= n_wtHfmf; i++) {
            if (n_wtHfmf % i == 0) return false;
        }
        return true;
    }
}
