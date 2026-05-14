public class T2_count_vowels_000166_B {
    public static int contaVogais(String s_swbDAC) {
        int c_juqAcW = 0;
        for (int i = 0; i < s_swbDAC.length(); i++) {
            char c_CGZVOm = Character.toLowerCase(s_swbDAC.charAt(i));
            if (c_CGZVOm=='a'||c_CGZVOm=='e'||c_CGZVOm=='i'||c_CGZVOm=='o'||c_CGZVOm=='u') c_juqAcW++;
        }
        return c_juqAcW;
    }
}
