public class T2_count_vowels_000094_B {
    public static int contaVogais2(String s_gioUAG) {
        int c_ciGaLX = 0;
        for (int i = 0; i < s_gioUAG.length(); i++) {
            char c_dKBmke = Character.toLowerCase(s_gioUAG.charAt(i));
            if (c_dKBmke=='a'||c_dKBmke=='e'||c_dKBmke=='i'||c_dKBmke=='o'||c_dKBmke=='u') c_ciGaLX++;
        }
        return c_ciGaLX;
    }
}
