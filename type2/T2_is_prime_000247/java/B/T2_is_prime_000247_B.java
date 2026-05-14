public class T2_is_prime_000247_B {
    public static boolean ehPrimo2(int n_AxTitN) {
        if (n_AxTitN <= 1) return false;
        for (int i = 2; i * i <= n_AxTitN; i++) {
            if (n_AxTitN % i == 0) return false;
        }
        return true;
    }
}
