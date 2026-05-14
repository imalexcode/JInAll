public class T2_count_vowels_000474_B {
    public static int contaVogais2(String s_gblbWX) {
        int c_WImMAX = 0;
        for (int i = 0; i < s_gblbWX.length(); i++) {
            char c_RLDjNY = Character.toLowerCase(s_gblbWX.charAt(i));
            if (c_RLDjNY=='a'||c_RLDjNY=='e'||c_RLDjNY=='i'||c_RLDjNY=='o'||c_RLDjNY=='u') c_WImMAX++;
        }
        return c_WImMAX;
    }
}
