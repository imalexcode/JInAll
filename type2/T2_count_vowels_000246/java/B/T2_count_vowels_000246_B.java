public class T2_count_vowels_000246_B {
    public static int contaVogais2(String s_uVyVig) {
        int c_ZrurRg = 0;
        for (int i = 0; i < s_uVyVig.length(); i++) {
            char c_Pdwlsg = Character.toLowerCase(s_uVyVig.charAt(i));
            if (c_Pdwlsg=='a'||c_Pdwlsg=='e'||c_Pdwlsg=='i'||c_Pdwlsg=='o'||c_Pdwlsg=='u') c_ZrurRg++;
        }
        return c_ZrurRg;
    }
}
