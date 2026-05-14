public class T2_count_vowels_000890_B {
    public static int contaVogais2(String s_OOqxan) {
        int c_sBJZuy = 0;
        for (int i = 0; i < s_OOqxan.length(); i++) {
            char c_gyCjep = Character.toLowerCase(s_OOqxan.charAt(i));
            if (c_gyCjep=='a'||c_gyCjep=='e'||c_gyCjep=='i'||c_gyCjep=='o'||c_gyCjep=='u') c_sBJZuy++;
        }
        return c_sBJZuy;
    }
}
