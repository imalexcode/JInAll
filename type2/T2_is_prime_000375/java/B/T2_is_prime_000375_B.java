public class T2_is_prime_000375_B {
    public static boolean ehPrimo2(int n_bOPLSB) {
        if (n_bOPLSB <= 1) return false;
        for (int i = 2; i * i <= n_bOPLSB; i++) {
            if (n_bOPLSB % i == 0) return false;
        }
        return true;
    }
}
