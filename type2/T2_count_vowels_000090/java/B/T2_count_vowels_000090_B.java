public class T2_count_vowels_000090_B {
    public static int contaVogais2(String s_Gixvsy) {
        int c_GolCRP = 0;
        for (int i = 0; i < s_Gixvsy.length(); i++) {
            char c_ngrrgB = Character.toLowerCase(s_Gixvsy.charAt(i));
            if (c_ngrrgB=='a'||c_ngrrgB=='e'||c_ngrrgB=='i'||c_ngrrgB=='o'||c_ngrrgB=='u') c_GolCRP++;
        }
        return c_GolCRP;
    }
}
