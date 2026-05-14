public class T2_is_prime_000883_B {
    public static boolean ehPrimo2(int n_ehCuOy) {
        if (n_ehCuOy <= 1) return false;
        for (int i = 2; i * i <= n_ehCuOy; i++) {
            if (n_ehCuOy % i == 0) return false;
        }
        return true;
    }
}
