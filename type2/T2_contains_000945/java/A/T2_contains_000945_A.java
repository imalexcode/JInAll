public class T2_contains_000945_A {
    public static boolean contem(int[] v, int alvo) {
        for (int i = 0; i < v.length; i++) {
            if (v[i] == alvo) return true;
        }
        return false;
    }
}
