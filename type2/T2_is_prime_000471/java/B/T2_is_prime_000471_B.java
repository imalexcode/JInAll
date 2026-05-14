public class T2_is_prime_000471_B {
    public static boolean ehPrimo2(int n_VdWlqJ) {
        if (n_VdWlqJ <= 1) return false;
        for (int i = 2; i * i <= n_VdWlqJ; i++) {
            if (n_VdWlqJ % i == 0) return false;
        }
        return true;
    }
}
