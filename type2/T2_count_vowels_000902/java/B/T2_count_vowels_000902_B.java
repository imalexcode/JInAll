public class T2_count_vowels_000902_B {
    public static int contaVogais2(String s_YEyyFY) {
        int c_tnakga = 0;
        for (int i = 0; i < s_YEyyFY.length(); i++) {
            char c_xJHOEl = Character.toLowerCase(s_YEyyFY.charAt(i));
            if (c_xJHOEl=='a'||c_xJHOEl=='e'||c_xJHOEl=='i'||c_xJHOEl=='o'||c_xJHOEl=='u') c_tnakga++;
        }
        return c_tnakga;
    }
}
