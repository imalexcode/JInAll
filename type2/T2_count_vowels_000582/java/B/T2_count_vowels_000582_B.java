public class T2_count_vowels_000582_B {
    public static int contaVogais2(String s_FmMpOi) {
        int c_XIEhxk = 0;
        for (int i = 0; i < s_FmMpOi.length(); i++) {
            char c_GhnXCz = Character.toLowerCase(s_FmMpOi.charAt(i));
            if (c_GhnXCz=='a'||c_GhnXCz=='e'||c_GhnXCz=='i'||c_GhnXCz=='o'||c_GhnXCz=='u') c_XIEhxk++;
        }
        return c_XIEhxk;
    }
}
