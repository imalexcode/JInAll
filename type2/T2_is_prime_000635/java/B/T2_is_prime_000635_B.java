public class T2_is_prime_000635_B {
    public static boolean ehPrimo2(int n_fabvnS) {
        if (n_fabvnS <= 1) return false;
        for (int i = 2; i * i <= n_fabvnS; i++) {
            if (n_fabvnS % i == 0) return false;
        }
        return true;
    }
}
