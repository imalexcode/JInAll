public class T2_count_vowels_000074_B {
    public static int contaVogais2(String s_UCyBkU) {
        int c_jTDuvj = 0;
        for (int i = 0; i < s_UCyBkU.length(); i++) {
            char c_QZEIUD = Character.toLowerCase(s_UCyBkU.charAt(i));
            if (c_QZEIUD=='a'||c_QZEIUD=='e'||c_QZEIUD=='i'||c_QZEIUD=='o'||c_QZEIUD=='u') c_jTDuvj++;
        }
        return c_jTDuvj;
    }
}
