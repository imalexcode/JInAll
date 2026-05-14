public class T2_count_vowels_000290_B {
    public static int contaVogais2(String s_FbgRlr) {
        int c_GyBRpb = 0;
        for (int i = 0; i < s_FbgRlr.length(); i++) {
            char c_IorshR = Character.toLowerCase(s_FbgRlr.charAt(i));
            if (c_IorshR=='a'||c_IorshR=='e'||c_IorshR=='i'||c_IorshR=='o'||c_IorshR=='u') c_GyBRpb++;
        }
        return c_GyBRpb;
    }
}
