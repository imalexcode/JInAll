public class T2_count_vowels_000990_B {
    public static int contaVogais2(String s_WuTyew) {
        int c_vwmIwm = 0;
        for (int i = 0; i < s_WuTyew.length(); i++) {
            char c_OeLPDH = Character.toLowerCase(s_WuTyew.charAt(i));
            if (c_OeLPDH=='a'||c_OeLPDH=='e'||c_OeLPDH=='i'||c_OeLPDH=='o'||c_OeLPDH=='u') c_vwmIwm++;
        }
        return c_vwmIwm;
    }
}
