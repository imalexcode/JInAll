public class T2_is_prime_000299_B {
    public static boolean ehPrimo2(int n_ILzXdL) {
        if (n_ILzXdL <= 1) return false;
        for (int i = 2; i * i <= n_ILzXdL; i++) {
            if (n_ILzXdL % i == 0) return false;
        }
        return true;
    }
}
