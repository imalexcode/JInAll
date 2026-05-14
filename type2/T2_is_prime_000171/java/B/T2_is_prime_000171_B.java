public class T2_is_prime_000171_B {
    public static boolean ehPrimo2(int n_gfPzbx) {
        if (n_gfPzbx <= 1) return false;
        for (int i = 2; i * i <= n_gfPzbx; i++) {
            if (n_gfPzbx % i == 0) return false;
        }
        return true;
    }
}
