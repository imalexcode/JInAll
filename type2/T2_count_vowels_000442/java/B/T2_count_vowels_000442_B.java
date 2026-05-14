public class T2_count_vowels_000442_B {
    public static int contaVogais2(String s_aGKzqU) {
        int c_GBJXDT = 0;
        for (int i = 0; i < s_aGKzqU.length(); i++) {
            char c_OyyqtO = Character.toLowerCase(s_aGKzqU.charAt(i));
            if (c_OyyqtO=='a'||c_OyyqtO=='e'||c_OyyqtO=='i'||c_OyyqtO=='o'||c_OyyqtO=='u') c_GBJXDT++;
        }
        return c_GBJXDT;
    }
}
