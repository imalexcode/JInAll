public class T1_contains_000461_A {
    public static boolean contem(int[] v, int alvo) {
        for (int i = 0; i < v.length; i++) {
            if (v[i] == alvo) return true;
        }
        return false;
    }
}
