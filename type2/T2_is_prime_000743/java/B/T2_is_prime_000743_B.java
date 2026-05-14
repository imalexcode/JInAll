public class T2_is_prime_000743_B {
    public static boolean ehPrimo2(int n_IXBbkk) {
        if (n_IXBbkk <= 1) return false;
        for (int i = 2; i * i <= n_IXBbkk; i++) {
            if (n_IXBbkk % i == 0) return false;
        }
        return true;
    }
}
