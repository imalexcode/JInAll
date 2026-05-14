public class T2_count_vowels_000870_B {
    public static int contaVogais2(String s_JJgHCJ) {
        int c_dHhufi = 0;
        for (int i = 0; i < s_JJgHCJ.length(); i++) {
            char c_sTUwEC = Character.toLowerCase(s_JJgHCJ.charAt(i));
            if (c_sTUwEC=='a'||c_sTUwEC=='e'||c_sTUwEC=='i'||c_sTUwEC=='o'||c_sTUwEC=='u') c_dHhufi++;
        }
        return c_dHhufi;
    }
}
