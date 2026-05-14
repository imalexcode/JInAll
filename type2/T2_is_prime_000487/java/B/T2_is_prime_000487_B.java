public class T2_is_prime_000487_B {
    public static boolean ehPrimo2(int n_tiMYxU) {
        if (n_tiMYxU <= 1) return false;
        for (int i = 2; i * i <= n_tiMYxU; i++) {
            if (n_tiMYxU % i == 0) return false;
        }
        return true;
    }
}
