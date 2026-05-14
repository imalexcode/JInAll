public class T2_count_vowels_000654_B {
    public static int contaVogais2(String s_wICQEm) {
        int c_eJHhZg = 0;
        for (int i = 0; i < s_wICQEm.length(); i++) {
            char c_BfJDIL = Character.toLowerCase(s_wICQEm.charAt(i));
            if (c_BfJDIL=='a'||c_BfJDIL=='e'||c_BfJDIL=='i'||c_BfJDIL=='o'||c_BfJDIL=='u') c_eJHhZg++;
        }
        return c_eJHhZg;
    }
}
