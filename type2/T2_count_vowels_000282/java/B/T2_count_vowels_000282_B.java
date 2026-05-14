public class T2_count_vowels_000282_B {
    public static int contaVogais2(String s_NeBaiV) {
        int c_dwlVzL = 0;
        for (int i = 0; i < s_NeBaiV.length(); i++) {
            char c_OfOxoE = Character.toLowerCase(s_NeBaiV.charAt(i));
            if (c_OfOxoE=='a'||c_OfOxoE=='e'||c_OfOxoE=='i'||c_OfOxoE=='o'||c_OfOxoE=='u') c_dwlVzL++;
        }
        return c_dwlVzL;
    }
}
