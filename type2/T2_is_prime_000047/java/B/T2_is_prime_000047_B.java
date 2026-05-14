public class T2_is_prime_000047_B {
    public static boolean ehPrimo2(int n_nLhAdJ) {
        if (n_nLhAdJ <= 1) return false;
        for (int i = 2; i * i <= n_nLhAdJ; i++) {
            if (n_nLhAdJ % i == 0) return false;
        }
        return true;
    }
}
