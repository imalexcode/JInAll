public class T2_count_vowels_000730_B {
    public static int contaVogais(String s_aBqbbi) {
        int c_lwpxyD = 0;
        for (int i = 0; i < s_aBqbbi.length(); i++) {
            char c_NajuHb = Character.toLowerCase(s_aBqbbi.charAt(i));
            if (c_NajuHb=='a'||c_NajuHb=='e'||c_NajuHb=='i'||c_NajuHb=='o'||c_NajuHb=='u') c_lwpxyD++;
        }
        return c_lwpxyD;
    }
}
