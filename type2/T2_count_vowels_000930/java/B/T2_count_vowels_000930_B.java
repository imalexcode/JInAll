public class T2_count_vowels_000930_B {
    public static int contaVogais2(String s_uUCFZR) {
        int c_wcaRza = 0;
        for (int i = 0; i < s_uUCFZR.length(); i++) {
            char c_dpLFaS = Character.toLowerCase(s_uUCFZR.charAt(i));
            if (c_dpLFaS=='a'||c_dpLFaS=='e'||c_dpLFaS=='i'||c_dpLFaS=='o'||c_dpLFaS=='u') c_wcaRza++;
        }
        return c_wcaRza;
    }
}
