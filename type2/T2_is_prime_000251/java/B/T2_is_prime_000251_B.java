public class T2_is_prime_000251_B {
    public static boolean ehPrimo2(int n_aHaeAb) {
        if (n_aHaeAb <= 1) return false;
        for (int i = 2; i * i <= n_aHaeAb; i++) {
            if (n_aHaeAb % i == 0) return false;
        }
        return true;
    }
}
