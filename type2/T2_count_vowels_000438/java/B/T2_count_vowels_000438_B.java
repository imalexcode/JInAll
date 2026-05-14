public class T2_count_vowels_000438_B {
    public static int contaVogais2(String s_hUpvdu) {
        int c_OCWebG = 0;
        for (int i = 0; i < s_hUpvdu.length(); i++) {
            char c_qwBYHP = Character.toLowerCase(s_hUpvdu.charAt(i));
            if (c_qwBYHP=='a'||c_qwBYHP=='e'||c_qwBYHP=='i'||c_qwBYHP=='o'||c_qwBYHP=='u') c_OCWebG++;
        }
        return c_OCWebG;
    }
}
