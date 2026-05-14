public class T2_count_vowels_000374_B {
    public static int contaVogais(String s_XgKBgt) {
        int c_jWxzEA = 0;
        for (int i = 0; i < s_XgKBgt.length(); i++) {
            char c_lrcYZa = Character.toLowerCase(s_XgKBgt.charAt(i));
            if (c_lrcYZa=='a'||c_lrcYZa=='e'||c_lrcYZa=='i'||c_lrcYZa=='o'||c_lrcYZa=='u') c_jWxzEA++;
        }
        return c_jWxzEA;
    }
}
