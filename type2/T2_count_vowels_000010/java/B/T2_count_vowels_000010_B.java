public class T2_count_vowels_000010_B {
    public static int contaVogais2(String s_xelzsJ) {
        int c_okTgdI = 0;
        for (int i = 0; i < s_xelzsJ.length(); i++) {
            char c_BpitGY = Character.toLowerCase(s_xelzsJ.charAt(i));
            if (c_BpitGY=='a'||c_BpitGY=='e'||c_BpitGY=='i'||c_BpitGY=='o'||c_BpitGY=='u') c_okTgdI++;
        }
        return c_okTgdI;
    }
}
