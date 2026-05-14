public class T2_count_vowels_000646_B {
    public static int contaVogais2(String s_Hbdwfo) {
        int c_CPVcRu = 0;
        for (int i = 0; i < s_Hbdwfo.length(); i++) {
            char c_BiVLRv = Character.toLowerCase(s_Hbdwfo.charAt(i));
            if (c_BiVLRv=='a'||c_BiVLRv=='e'||c_BiVLRv=='i'||c_BiVLRv=='o'||c_BiVLRv=='u') c_CPVcRu++;
        }
        return c_CPVcRu;
    }
}
