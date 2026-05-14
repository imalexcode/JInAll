public class T2_is_prime_000831_B {
    public static boolean ehPrimo(int n_ebcmbP) {
        if (n_ebcmbP <= 1) return false;
        for (int i = 2; i * i <= n_ebcmbP; i++) {
            if (n_ebcmbP % i == 0) return false;
        }
        return true;
    }
}
