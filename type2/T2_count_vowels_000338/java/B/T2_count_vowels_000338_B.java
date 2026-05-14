public class T2_count_vowels_000338_B {
    public static int contaVogais2(String s_JVHBCY) {
        int c_iunbqn = 0;
        for (int i = 0; i < s_JVHBCY.length(); i++) {
            char c_MLtoRm = Character.toLowerCase(s_JVHBCY.charAt(i));
            if (c_MLtoRm=='a'||c_MLtoRm=='e'||c_MLtoRm=='i'||c_MLtoRm=='o'||c_MLtoRm=='u') c_iunbqn++;
        }
        return c_iunbqn;
    }
}
