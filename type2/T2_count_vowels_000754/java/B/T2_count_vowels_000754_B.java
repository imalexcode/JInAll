public class T2_count_vowels_000754_B {
    public static int contaVogais2(String s_njSGan) {
        int c_MdqRlk = 0;
        for (int i = 0; i < s_njSGan.length(); i++) {
            char c_YAiuNT = Character.toLowerCase(s_njSGan.charAt(i));
            if (c_YAiuNT=='a'||c_YAiuNT=='e'||c_YAiuNT=='i'||c_YAiuNT=='o'||c_YAiuNT=='u') c_MdqRlk++;
        }
        return c_MdqRlk;
    }
}
