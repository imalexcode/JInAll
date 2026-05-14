public class T2_is_prime_000083_B {
    public static boolean ehPrimo2(int n_KibKtp) {
        if (n_KibKtp <= 1) return false;
        for (int i = 2; i * i <= n_KibKtp; i++) {
            if (n_KibKtp % i == 0) return false;
        }
        return true;
    }
}
