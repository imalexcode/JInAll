public class T2_count_vowels_000734_B {
    public static int contaVogais2(String s_LcwdlE) {
        int c_HTNksO = 0;
        for (int i = 0; i < s_LcwdlE.length(); i++) {
            char c_bQXuCR = Character.toLowerCase(s_LcwdlE.charAt(i));
            if (c_bQXuCR=='a'||c_bQXuCR=='e'||c_bQXuCR=='i'||c_bQXuCR=='o'||c_bQXuCR=='u') c_HTNksO++;
        }
        return c_HTNksO;
    }
}
