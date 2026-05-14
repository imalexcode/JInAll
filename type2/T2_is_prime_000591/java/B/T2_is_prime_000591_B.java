public class T2_is_prime_000591_B {
    public static boolean ehPrimo2(int n_zDLPdP) {
        if (n_zDLPdP <= 1) return false;
        for (int i = 2; i * i <= n_zDLPdP; i++) {
            if (n_zDLPdP % i == 0) return false;
        }
        return true;
    }
}
