public class T2_is_prime_000323_B {
    public static boolean ehPrimo2(int n_jDDiOE) {
        if (n_jDDiOE <= 1) return false;
        for (int i = 2; i * i <= n_jDDiOE; i++) {
            if (n_jDDiOE % i == 0) return false;
        }
        return true;
    }
}
