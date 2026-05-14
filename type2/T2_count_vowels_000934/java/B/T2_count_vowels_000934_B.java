public class T2_count_vowels_000934_B {
    public static int contaVogais2(String s_UeYuov) {
        int c_QtCdWQ = 0;
        for (int i = 0; i < s_UeYuov.length(); i++) {
            char c_foAmIL = Character.toLowerCase(s_UeYuov.charAt(i));
            if (c_foAmIL=='a'||c_foAmIL=='e'||c_foAmIL=='i'||c_foAmIL=='o'||c_foAmIL=='u') c_QtCdWQ++;
        }
        return c_QtCdWQ;
    }
}
