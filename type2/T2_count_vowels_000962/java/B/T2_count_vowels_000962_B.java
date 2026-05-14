public class T2_count_vowels_000962_B {
    public static int contaVogais(String s_TFEwvk) {
        int c_frwhXP = 0;
        for (int i = 0; i < s_TFEwvk.length(); i++) {
            char c_ngRHGW = Character.toLowerCase(s_TFEwvk.charAt(i));
            if (c_ngRHGW=='a'||c_ngRHGW=='e'||c_ngRHGW=='i'||c_ngRHGW=='o'||c_ngRHGW=='u') c_frwhXP++;
        }
        return c_frwhXP;
    }
}
