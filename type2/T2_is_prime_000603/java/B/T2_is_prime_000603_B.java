public class T2_is_prime_000603_B {
    public static boolean ehPrimo2(int n_MtrZlp) {
        if (n_MtrZlp <= 1) return false;
        for (int i = 2; i * i <= n_MtrZlp; i++) {
            if (n_MtrZlp % i == 0) return false;
        }
        return true;
    }
}
