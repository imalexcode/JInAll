public class T2_count_vowels_000698_B {
    public static int contaVogais2(String s_glidvA) {
        int c_btWEoT = 0;
        for (int i = 0; i < s_glidvA.length(); i++) {
            char c_LNVrrr = Character.toLowerCase(s_glidvA.charAt(i));
            if (c_LNVrrr=='a'||c_LNVrrr=='e'||c_LNVrrr=='i'||c_LNVrrr=='o'||c_LNVrrr=='u') c_btWEoT++;
        }
        return c_btWEoT;
    }
}
