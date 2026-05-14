public class T2_count_vowels_000798_B {
    public static int contaVogais2(String s_CVWvCI) {
        int c_xpyvAF = 0;
        for (int i = 0; i < s_CVWvCI.length(); i++) {
            char c_aSuqON = Character.toLowerCase(s_CVWvCI.charAt(i));
            if (c_aSuqON=='a'||c_aSuqON=='e'||c_aSuqON=='i'||c_aSuqON=='o'||c_aSuqON=='u') c_xpyvAF++;
        }
        return c_xpyvAF;
    }
}
