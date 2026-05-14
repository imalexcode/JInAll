public class T2_count_vowels_000154_B {
    public static int contaVogais2(String s_zsplLn) {
        int c_tiVFRM = 0;
        for (int i = 0; i < s_zsplLn.length(); i++) {
            char c_oQYFLL = Character.toLowerCase(s_zsplLn.charAt(i));
            if (c_oQYFLL=='a'||c_oQYFLL=='e'||c_oQYFLL=='i'||c_oQYFLL=='o'||c_oQYFLL=='u') c_tiVFRM++;
        }
        return c_tiVFRM;
    }
}
