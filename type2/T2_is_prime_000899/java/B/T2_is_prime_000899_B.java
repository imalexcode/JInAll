public class T2_is_prime_000899_B {
    public static boolean ehPrimo2(int n_jiMLov) {
        if (n_jiMLov <= 1) return false;
        for (int i = 2; i * i <= n_jiMLov; i++) {
            if (n_jiMLov % i == 0) return false;
        }
        return true;
    }
}
