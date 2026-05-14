public class T2_count_vowels_000998_B {
    public static int contaVogais2(String s_xLnTmD) {
        int c_fALsYV = 0;
        for (int i = 0; i < s_xLnTmD.length(); i++) {
            char c_fKkTHh = Character.toLowerCase(s_xLnTmD.charAt(i));
            if (c_fKkTHh=='a'||c_fKkTHh=='e'||c_fKkTHh=='i'||c_fKkTHh=='o'||c_fKkTHh=='u') c_fALsYV++;
        }
        return c_fALsYV;
    }
}
