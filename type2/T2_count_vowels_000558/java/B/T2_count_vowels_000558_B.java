public class T2_count_vowels_000558_B {
    public static int contaVogais2(String s_MkoYvF) {
        int c_XsBhjc = 0;
        for (int i = 0; i < s_MkoYvF.length(); i++) {
            char c_piAumy = Character.toLowerCase(s_MkoYvF.charAt(i));
            if (c_piAumy=='a'||c_piAumy=='e'||c_piAumy=='i'||c_piAumy=='o'||c_piAumy=='u') c_XsBhjc++;
        }
        return c_XsBhjc;
    }
}
