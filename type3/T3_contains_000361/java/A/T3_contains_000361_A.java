public class T3_contains_000361_A {
    public static boolean contem(int[] v, int alvo) {
        for (int i = 0; i < v.length; i++) {
            if (v[i] == alvo) return true;
        }
        return false;
    }
}
