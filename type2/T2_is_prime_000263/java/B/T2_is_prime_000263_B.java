public class T2_is_prime_000263_B {
    public static boolean ehPrimo2(int n_Cudkoh) {
        if (n_Cudkoh <= 1) return false;
        for (int i = 2; i * i <= n_Cudkoh; i++) {
            if (n_Cudkoh % i == 0) return false;
        }
        return true;
    }
}
