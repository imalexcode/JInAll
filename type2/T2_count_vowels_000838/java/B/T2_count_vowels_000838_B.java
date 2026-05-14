public class T2_count_vowels_000838_B {
    public static int contaVogais2(String s_MgpruB) {
        int c_MJKdhN = 0;
        for (int i = 0; i < s_MgpruB.length(); i++) {
            char c_PzKJBX = Character.toLowerCase(s_MgpruB.charAt(i));
            if (c_PzKJBX=='a'||c_PzKJBX=='e'||c_PzKJBX=='i'||c_PzKJBX=='o'||c_PzKJBX=='u') c_MJKdhN++;
        }
        return c_MJKdhN;
    }
}
