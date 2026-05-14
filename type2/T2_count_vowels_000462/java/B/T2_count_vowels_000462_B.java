public class T2_count_vowels_000462_B {
    public static int contaVogais2(String s_dYumJw) {
        int c_Kcocjt = 0;
        for (int i = 0; i < s_dYumJw.length(); i++) {
            char c_PigSAL = Character.toLowerCase(s_dYumJw.charAt(i));
            if (c_PigSAL=='a'||c_PigSAL=='e'||c_PigSAL=='i'||c_PigSAL=='o'||c_PigSAL=='u') c_Kcocjt++;
        }
        return c_Kcocjt;
    }
}
