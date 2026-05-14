public class T2_count_vowels_000150_B {
    public static int contaVogais2(String s_XDqtjI) {
        int c_kHUfQi = 0;
        for (int i = 0; i < s_XDqtjI.length(); i++) {
            char c_BKTTdU = Character.toLowerCase(s_XDqtjI.charAt(i));
            if (c_BKTTdU=='a'||c_BKTTdU=='e'||c_BKTTdU=='i'||c_BKTTdU=='o'||c_BKTTdU=='u') c_kHUfQi++;
        }
        return c_kHUfQi;
    }
}
