public class T2_count_vowels_000682_B {
    public static int contaVogais(String s_JyhKRb) {
        int c_lUrZXz = 0;
        for (int i = 0; i < s_JyhKRb.length(); i++) {
            char c_HQcUaa = Character.toLowerCase(s_JyhKRb.charAt(i));
            if (c_HQcUaa=='a'||c_HQcUaa=='e'||c_HQcUaa=='i'||c_HQcUaa=='o'||c_HQcUaa=='u') c_lUrZXz++;
        }
        return c_lUrZXz;
    }
}
