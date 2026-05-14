public class T2_count_vowels_000718_B {
    public static int contaVogais2(String s_iewUaK) {
        int c_KFxCyU = 0;
        for (int i = 0; i < s_iewUaK.length(); i++) {
            char c_BfumJJ = Character.toLowerCase(s_iewUaK.charAt(i));
            if (c_BfumJJ=='a'||c_BfumJJ=='e'||c_BfumJJ=='i'||c_BfumJJ=='o'||c_BfumJJ=='u') c_KFxCyU++;
        }
        return c_KFxCyU;
    }
}
