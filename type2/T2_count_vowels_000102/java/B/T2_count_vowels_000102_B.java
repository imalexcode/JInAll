public class T2_count_vowels_000102_B {
    public static int contaVogais2(String s_ZfMiFK) {
        int c_SnGcfb = 0;
        for (int i = 0; i < s_ZfMiFK.length(); i++) {
            char c_mELFYr = Character.toLowerCase(s_ZfMiFK.charAt(i));
            if (c_mELFYr=='a'||c_mELFYr=='e'||c_mELFYr=='i'||c_mELFYr=='o'||c_mELFYr=='u') c_SnGcfb++;
        }
        return c_SnGcfb;
    }
}
