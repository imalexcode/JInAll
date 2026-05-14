public class T2_count_vowels_000498_B {
    public static int contaVogais2(String s_JyAexM) {
        int c_dBKZTO = 0;
        for (int i = 0; i < s_JyAexM.length(); i++) {
            char c_hrBBRd = Character.toLowerCase(s_JyAexM.charAt(i));
            if (c_hrBBRd=='a'||c_hrBBRd=='e'||c_hrBBRd=='i'||c_hrBBRd=='o'||c_hrBBRd=='u') c_dBKZTO++;
        }
        return c_dBKZTO;
    }
}
