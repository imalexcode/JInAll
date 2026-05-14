public class T2_count_vowels_000882_B {
    public static int contaVogais2(String s_aJWXcp) {
        int c_GbCNrg = 0;
        for (int i = 0; i < s_aJWXcp.length(); i++) {
            char c_riYWqh = Character.toLowerCase(s_aJWXcp.charAt(i));
            if (c_riYWqh=='a'||c_riYWqh=='e'||c_riYWqh=='i'||c_riYWqh=='o'||c_riYWqh=='u') c_GbCNrg++;
        }
        return c_GbCNrg;
    }
}
