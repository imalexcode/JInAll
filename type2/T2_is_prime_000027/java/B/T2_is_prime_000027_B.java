public class T2_is_prime_000027_B {
    public static boolean ehPrimo2(int n_VaZWIq) {
        if (n_VaZWIq <= 1) return false;
        for (int i = 2; i * i <= n_VaZWIq; i++) {
            if (n_VaZWIq % i == 0) return false;
        }
        return true;
    }
}
