public class T2_is_prime_000331_B {
    public static boolean ehPrimo2(int n_azfjnJ) {
        if (n_azfjnJ <= 1) return false;
        for (int i = 2; i * i <= n_azfjnJ; i++) {
            if (n_azfjnJ % i == 0) return false;
        }
        return true;
    }
}
