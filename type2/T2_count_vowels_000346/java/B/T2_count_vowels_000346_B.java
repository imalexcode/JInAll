public class T2_count_vowels_000346_B {
    public static int contaVogais2(String s_YnXVlj) {
        int c_SfOGBV = 0;
        for (int i = 0; i < s_YnXVlj.length(); i++) {
            char c_xZPdyA = Character.toLowerCase(s_YnXVlj.charAt(i));
            if (c_xZPdyA=='a'||c_xZPdyA=='e'||c_xZPdyA=='i'||c_xZPdyA=='o'||c_xZPdyA=='u') c_SfOGBV++;
        }
        return c_SfOGBV;
    }
}
