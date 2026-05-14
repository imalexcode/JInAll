public class T2_count_vowels_000738_B {
    public static int contaVogais2(String s_vqKUsC) {
        int c_DXPPTs = 0;
        for (int i = 0; i < s_vqKUsC.length(); i++) {
            char c_KAfgkJ = Character.toLowerCase(s_vqKUsC.charAt(i));
            if (c_KAfgkJ=='a'||c_KAfgkJ=='e'||c_KAfgkJ=='i'||c_KAfgkJ=='o'||c_KAfgkJ=='u') c_DXPPTs++;
        }
        return c_DXPPTs;
    }
}
