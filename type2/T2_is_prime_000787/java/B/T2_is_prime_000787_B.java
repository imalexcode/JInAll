public class T2_is_prime_000787_B {
    public static boolean ehPrimo2(int n_AxIjID) {
        if (n_AxIjID <= 1) return false;
        for (int i = 2; i * i <= n_AxIjID; i++) {
            if (n_AxIjID % i == 0) return false;
        }
        return true;
    }
}
