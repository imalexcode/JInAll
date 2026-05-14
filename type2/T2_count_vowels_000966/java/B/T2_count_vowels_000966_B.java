public class T2_count_vowels_000966_B {
    public static int contaVogais2(String s_JUSPIf) {
        int c_ahgAFl = 0;
        for (int i = 0; i < s_JUSPIf.length(); i++) {
            char c_MHHBmE = Character.toLowerCase(s_JUSPIf.charAt(i));
            if (c_MHHBmE=='a'||c_MHHBmE=='e'||c_MHHBmE=='i'||c_MHHBmE=='o'||c_MHHBmE=='u') c_ahgAFl++;
        }
        return c_ahgAFl;
    }
}
