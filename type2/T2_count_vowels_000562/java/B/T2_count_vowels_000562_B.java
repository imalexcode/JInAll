public class T2_count_vowels_000562_B {
    public static int contaVogais2(String s_FDZxwN) {
        int c_FaUqHD = 0;
        for (int i = 0; i < s_FDZxwN.length(); i++) {
            char c_uHPCVu = Character.toLowerCase(s_FDZxwN.charAt(i));
            if (c_uHPCVu=='a'||c_uHPCVu=='e'||c_uHPCVu=='i'||c_uHPCVu=='o'||c_uHPCVu=='u') c_FaUqHD++;
        }
        return c_FaUqHD;
    }
}
