public class T2_is_prime_000035_B {
    public static boolean ehPrimo2(int n_MIEHwK) {
        if (n_MIEHwK <= 1) return false;
        for (int i = 2; i * i <= n_MIEHwK; i++) {
            if (n_MIEHwK % i == 0) return false;
        }
        return true;
    }
}
