public class T2_is_prime_000931_B {
    public static boolean ehPrimo2(int n_gWOJQS) {
        if (n_gWOJQS <= 1) return false;
        for (int i = 2; i * i <= n_gWOJQS; i++) {
            if (n_gWOJQS % i == 0) return false;
        }
        return true;
    }
}
