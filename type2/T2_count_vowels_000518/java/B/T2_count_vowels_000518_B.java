public class T2_count_vowels_000518_B {
    public static int contaVogais2(String s_CrMwqO) {
        int c_TVbHdq = 0;
        for (int i = 0; i < s_CrMwqO.length(); i++) {
            char c_HQtCIS = Character.toLowerCase(s_CrMwqO.charAt(i));
            if (c_HQtCIS=='a'||c_HQtCIS=='e'||c_HQtCIS=='i'||c_HQtCIS=='o'||c_HQtCIS=='u') c_TVbHdq++;
        }
        return c_TVbHdq;
    }
}
