public class T2_is_prime_000823_B {
    public static boolean ehPrimo2(int n_DCkara) {
        if (n_DCkara <= 1) return false;
        for (int i = 2; i * i <= n_DCkara; i++) {
            if (n_DCkara % i == 0) return false;
        }
        return true;
    }
}
