public class T2_is_prime_000599_B {
    public static boolean ehPrimo2(int n_KWnfeZ) {
        if (n_KWnfeZ <= 1) return false;
        for (int i = 2; i * i <= n_KWnfeZ; i++) {
            if (n_KWnfeZ % i == 0) return false;
        }
        return true;
    }
}
