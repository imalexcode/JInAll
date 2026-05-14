public class T2_count_vowels_000354_B {
    public static int contaVogais2(String s_zmULCd) {
        int c_EMdOMO = 0;
        for (int i = 0; i < s_zmULCd.length(); i++) {
            char c_XoeduL = Character.toLowerCase(s_zmULCd.charAt(i));
            if (c_XoeduL=='a'||c_XoeduL=='e'||c_XoeduL=='i'||c_XoeduL=='o'||c_XoeduL=='u') c_EMdOMO++;
        }
        return c_EMdOMO;
    }
}
