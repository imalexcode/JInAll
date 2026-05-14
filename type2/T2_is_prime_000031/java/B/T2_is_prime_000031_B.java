public class T2_is_prime_000031_B {
    public static boolean ehPrimo2(int n_LrBokf) {
        if (n_LrBokf <= 1) return false;
        for (int i = 2; i * i <= n_LrBokf; i++) {
            if (n_LrBokf % i == 0) return false;
        }
        return true;
    }
}
