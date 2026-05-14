public class T2_count_vowels_000418_B {
    public static int contaVogais2(String s_mdMLhH) {
        int c_YWHQyj = 0;
        for (int i = 0; i < s_mdMLhH.length(); i++) {
            char c_OpCTGW = Character.toLowerCase(s_mdMLhH.charAt(i));
            if (c_OpCTGW=='a'||c_OpCTGW=='e'||c_OpCTGW=='i'||c_OpCTGW=='o'||c_OpCTGW=='u') c_YWHQyj++;
        }
        return c_YWHQyj;
    }
}
