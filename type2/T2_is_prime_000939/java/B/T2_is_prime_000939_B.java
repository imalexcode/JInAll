public class T2_is_prime_000939_B {
    public static boolean ehPrimo2(int n_WDikmE) {
        if (n_WDikmE <= 1) return false;
        for (int i = 2; i * i <= n_WDikmE; i++) {
            if (n_WDikmE % i == 0) return false;
        }
        return true;
    }
}
