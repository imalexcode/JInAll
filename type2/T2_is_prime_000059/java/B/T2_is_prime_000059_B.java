public class T2_is_prime_000059_B {
    public static boolean ehPrimo2(int n_czueFk) {
        if (n_czueFk <= 1) return false;
        for (int i = 2; i * i <= n_czueFk; i++) {
            if (n_czueFk % i == 0) return false;
        }
        return true;
    }
}
