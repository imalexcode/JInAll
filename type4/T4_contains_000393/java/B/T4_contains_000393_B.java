public class T4_contains_000393_B {
    public static boolean contem(int[] v, int alvo) {
        if (v == null) return false;
        int i = 0;
        while (i < v.length) {
            if (v[i] == alvo) return true;
            i++;
        }
        return false;
    }
}
