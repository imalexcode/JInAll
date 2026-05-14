public class T2_count_vowels_000182_B {
    public static int contaVogais2(String s_eKTLuZ) {
        int c_tGnbjy = 0;
        for (int i = 0; i < s_eKTLuZ.length(); i++) {
            char c_HOmSbg = Character.toLowerCase(s_eKTLuZ.charAt(i));
            if (c_HOmSbg=='a'||c_HOmSbg=='e'||c_HOmSbg=='i'||c_HOmSbg=='o'||c_HOmSbg=='u') c_tGnbjy++;
        }
        return c_tGnbjy;
    }
}
