public class T2_is_prime_000675_B {
    public static boolean ehPrimo(int n_amPMSU) {
        if (n_amPMSU <= 1) return false;
        for (int i = 2; i * i <= n_amPMSU; i++) {
            if (n_amPMSU % i == 0) return false;
        }
        return true;
    }
}
