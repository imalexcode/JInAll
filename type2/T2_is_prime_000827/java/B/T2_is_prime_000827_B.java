public class T2_is_prime_000827_B {
    public static boolean ehPrimo2(int n_MjpeOg) {
        if (n_MjpeOg <= 1) return false;
        for (int i = 2; i * i <= n_MjpeOg; i++) {
            if (n_MjpeOg % i == 0) return false;
        }
        return true;
    }
}
