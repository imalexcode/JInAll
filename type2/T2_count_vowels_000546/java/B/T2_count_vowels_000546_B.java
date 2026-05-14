public class T2_count_vowels_000546_B {
    public static int contaVogais2(String s_AGLSZA) {
        int c_WeatKL = 0;
        for (int i = 0; i < s_AGLSZA.length(); i++) {
            char c_EAgyms = Character.toLowerCase(s_AGLSZA.charAt(i));
            if (c_EAgyms=='a'||c_EAgyms=='e'||c_EAgyms=='i'||c_EAgyms=='o'||c_EAgyms=='u') c_WeatKL++;
        }
        return c_WeatKL;
    }
}
