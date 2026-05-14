public class T2_is_prime_000723_B {
    public static boolean ehPrimo2(int n_gIVlTU) {
        if (n_gIVlTU <= 1) return false;
        for (int i = 2; i * i <= n_gIVlTU; i++) {
            if (n_gIVlTU % i == 0) return false;
        }
        return true;
    }
}
