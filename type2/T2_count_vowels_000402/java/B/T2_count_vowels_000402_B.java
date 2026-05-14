public class T2_count_vowels_000402_B {
    public static int contaVogais2(String s_OJKkAm) {
        int c_aOvAeA = 0;
        for (int i = 0; i < s_OJKkAm.length(); i++) {
            char c_rRcHlh = Character.toLowerCase(s_OJKkAm.charAt(i));
            if (c_rRcHlh=='a'||c_rRcHlh=='e'||c_rRcHlh=='i'||c_rRcHlh=='o'||c_rRcHlh=='u') c_aOvAeA++;
        }
        return c_aOvAeA;
    }
}
