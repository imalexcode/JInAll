public class T2_is_prime_000463_B {
    public static boolean ehPrimo2(int n_JybUiw) {
        if (n_JybUiw <= 1) return false;
        for (int i = 2; i * i <= n_JybUiw; i++) {
            if (n_JybUiw % i == 0) return false;
        }
        return true;
    }
}
