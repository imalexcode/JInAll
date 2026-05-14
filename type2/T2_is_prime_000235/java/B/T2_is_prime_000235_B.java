public class T2_is_prime_000235_B {
    public static boolean ehPrimo2(int n_CnndHb) {
        if (n_CnndHb <= 1) return false;
        for (int i = 2; i * i <= n_CnndHb; i++) {
            if (n_CnndHb % i == 0) return false;
        }
        return true;
    }
}
