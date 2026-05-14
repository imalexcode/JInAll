public class T2_count_vowels_000226_B {
    public static int contaVogais2(String s_wWJaHg) {
        int c_aiFQxI = 0;
        for (int i = 0; i < s_wWJaHg.length(); i++) {
            char c_hSjYEx = Character.toLowerCase(s_wWJaHg.charAt(i));
            if (c_hSjYEx=='a'||c_hSjYEx=='e'||c_hSjYEx=='i'||c_hSjYEx=='o'||c_hSjYEx=='u') c_aiFQxI++;
        }
        return c_aiFQxI;
    }
}
