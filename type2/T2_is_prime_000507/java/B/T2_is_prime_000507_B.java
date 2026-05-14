public class T2_is_prime_000507_B {
    public static boolean ehPrimo(int n_arqbFi) {
        if (n_arqbFi <= 1) return false;
        for (int i = 2; i * i <= n_arqbFi; i++) {
            if (n_arqbFi % i == 0) return false;
        }
        return true;
    }
}
