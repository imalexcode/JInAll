public class T2_is_prime_000479_B {
    public static boolean ehPrimo(int n_MreTfo) {
        if (n_MreTfo <= 1) return false;
        for (int i = 2; i * i <= n_MreTfo; i++) {
            if (n_MreTfo % i == 0) return false;
        }
        return true;
    }
}
