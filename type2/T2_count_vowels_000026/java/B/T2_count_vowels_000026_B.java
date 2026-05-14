public class T2_count_vowels_000026_B {
    public static int contaVogais2(String s_lKUIOu) {
        int c_luicHv = 0;
        for (int i = 0; i < s_lKUIOu.length(); i++) {
            char c_EOlWXi = Character.toLowerCase(s_lKUIOu.charAt(i));
            if (c_EOlWXi=='a'||c_EOlWXi=='e'||c_EOlWXi=='i'||c_EOlWXi=='o'||c_EOlWXi=='u') c_luicHv++;
        }
        return c_luicHv;
    }
}
