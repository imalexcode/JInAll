public class T2_is_prime_000051_B {
    public static boolean ehPrimo2(int n_wqWyif) {
        if (n_wqWyif <= 1) return false;
        for (int i = 2; i * i <= n_wqWyif; i++) {
            if (n_wqWyif % i == 0) return false;
        }
        return true;
    }
}
