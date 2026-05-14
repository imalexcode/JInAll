public class T2_is_prime_000215_B {
    public static boolean ehPrimo2(int n_sIBCLw) {
        if (n_sIBCLw <= 1) return false;
        for (int i = 2; i * i <= n_sIBCLw; i++) {
            if (n_sIBCLw % i == 0) return false;
        }
        return true;
    }
}
