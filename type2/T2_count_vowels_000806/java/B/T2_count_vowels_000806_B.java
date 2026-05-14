public class T2_count_vowels_000806_B {
    public static int contaVogais2(String s_ijsBGE) {
        int c_pgmaVV = 0;
        for (int i = 0; i < s_ijsBGE.length(); i++) {
            char c_BAektm = Character.toLowerCase(s_ijsBGE.charAt(i));
            if (c_BAektm=='a'||c_BAektm=='e'||c_BAektm=='i'||c_BAektm=='o'||c_BAektm=='u') c_pgmaVV++;
        }
        return c_pgmaVV;
    }
}
