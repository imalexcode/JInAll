public class T2_is_prime_000079_B {
    public static boolean ehPrimo2(int n_NIhWeh) {
        if (n_NIhWeh <= 1) return false;
        for (int i = 2; i * i <= n_NIhWeh; i++) {
            if (n_NIhWeh % i == 0) return false;
        }
        return true;
    }
}
