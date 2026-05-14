public class T2_count_vowels_000810_B {
    public static int contaVogais(String s_pKmVUr) {
        int c_Ftvjnw = 0;
        for (int i = 0; i < s_pKmVUr.length(); i++) {
            char c_qvoxyK = Character.toLowerCase(s_pKmVUr.charAt(i));
            if (c_qvoxyK=='a'||c_qvoxyK=='e'||c_qvoxyK=='i'||c_qvoxyK=='o'||c_qvoxyK=='u') c_Ftvjnw++;
        }
        return c_Ftvjnw;
    }
}
