public class T2_count_vowels_000042_B {
    public static int contaVogais2(String s_WIDkAi) {
        int c_wfMguF = 0;
        for (int i = 0; i < s_WIDkAi.length(); i++) {
            char c_GBWeFt = Character.toLowerCase(s_WIDkAi.charAt(i));
            if (c_GBWeFt=='a'||c_GBWeFt=='e'||c_GBWeFt=='i'||c_GBWeFt=='o'||c_GBWeFt=='u') c_wfMguF++;
        }
        return c_wfMguF;
    }
}
