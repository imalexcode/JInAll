public class T2_count_vowels_000510_B {
    public static int contaVogais2(String s_IrJHXn) {
        int c_SAirCa = 0;
        for (int i = 0; i < s_IrJHXn.length(); i++) {
            char c_vCFarY = Character.toLowerCase(s_IrJHXn.charAt(i));
            if (c_vCFarY=='a'||c_vCFarY=='e'||c_vCFarY=='i'||c_vCFarY=='o'||c_vCFarY=='u') c_SAirCa++;
        }
        return c_SAirCa;
    }
}
