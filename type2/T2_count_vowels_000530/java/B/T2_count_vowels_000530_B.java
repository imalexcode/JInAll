public class T2_count_vowels_000530_B {
    public static int contaVogais2(String s_NGvBYU) {
        int c_WHlhPd = 0;
        for (int i = 0; i < s_NGvBYU.length(); i++) {
            char c_usQENv = Character.toLowerCase(s_NGvBYU.charAt(i));
            if (c_usQENv=='a'||c_usQENv=='e'||c_usQENv=='i'||c_usQENv=='o'||c_usQENv=='u') c_WHlhPd++;
        }
        return c_WHlhPd;
    }
}
