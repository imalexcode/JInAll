public class T2_count_vowels_000554_B {
    public static int contaVogais2(String s_zJnnPZ) {
        int c_VwfMyO = 0;
        for (int i = 0; i < s_zJnnPZ.length(); i++) {
            char c_KQFyVh = Character.toLowerCase(s_zJnnPZ.charAt(i));
            if (c_KQFyVh=='a'||c_KQFyVh=='e'||c_KQFyVh=='i'||c_KQFyVh=='o'||c_KQFyVh=='u') c_VwfMyO++;
        }
        return c_VwfMyO;
    }
}
