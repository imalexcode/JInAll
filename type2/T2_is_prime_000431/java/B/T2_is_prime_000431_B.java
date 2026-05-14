public class T2_is_prime_000431_B {
    public static boolean ehPrimo2(int n_ANDcui) {
        if (n_ANDcui <= 1) return false;
        for (int i = 2; i * i <= n_ANDcui; i++) {
            if (n_ANDcui % i == 0) return false;
        }
        return true;
    }
}
