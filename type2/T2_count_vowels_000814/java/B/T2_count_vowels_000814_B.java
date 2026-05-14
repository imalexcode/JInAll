public class T2_count_vowels_000814_B {
    public static int contaVogais2(String s_AbyScf) {
        int c_SVeyXE = 0;
        for (int i = 0; i < s_AbyScf.length(); i++) {
            char c_bclgFj = Character.toLowerCase(s_AbyScf.charAt(i));
            if (c_bclgFj=='a'||c_bclgFj=='e'||c_bclgFj=='i'||c_bclgFj=='o'||c_bclgFj=='u') c_SVeyXE++;
        }
        return c_SVeyXE;
    }
}
