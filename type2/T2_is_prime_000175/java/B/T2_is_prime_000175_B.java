public class T2_is_prime_000175_B {
    public static boolean ehPrimo2(int n_utJbxt) {
        if (n_utJbxt <= 1) return false;
        for (int i = 2; i * i <= n_utJbxt; i++) {
            if (n_utJbxt % i == 0) return false;
        }
        return true;
    }
}
