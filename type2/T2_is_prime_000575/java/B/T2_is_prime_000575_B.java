public class T2_is_prime_000575_B {
    public static boolean ehPrimo2(int n_iKjQUA) {
        if (n_iKjQUA <= 1) return false;
        for (int i = 2; i * i <= n_iKjQUA; i++) {
            if (n_iKjQUA % i == 0) return false;
        }
        return true;
    }
}
