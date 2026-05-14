public class T2_is_prime_000451_B {
    public static boolean ehPrimo2(int n_VTykFq) {
        if (n_VTykFq <= 1) return false;
        for (int i = 2; i * i <= n_VTykFq; i++) {
            if (n_VTykFq % i == 0) return false;
        }
        return true;
    }
}
