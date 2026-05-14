public class T2_is_prime_000123_B {
    public static boolean ehPrimo2(int n_oHvPlI) {
        if (n_oHvPlI <= 1) return false;
        for (int i = 2; i * i <= n_oHvPlI; i++) {
            if (n_oHvPlI % i == 0) return false;
        }
        return true;
    }
}
