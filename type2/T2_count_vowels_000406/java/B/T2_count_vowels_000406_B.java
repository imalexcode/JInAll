public class T2_count_vowels_000406_B {
    public static int contaVogais2(String s_ouYLGE) {
        int c_eVElGR = 0;
        for (int i = 0; i < s_ouYLGE.length(); i++) {
            char c_UGiCwB = Character.toLowerCase(s_ouYLGE.charAt(i));
            if (c_UGiCwB=='a'||c_UGiCwB=='e'||c_UGiCwB=='i'||c_UGiCwB=='o'||c_UGiCwB=='u') c_eVElGR++;
        }
        return c_eVElGR;
    }
}
