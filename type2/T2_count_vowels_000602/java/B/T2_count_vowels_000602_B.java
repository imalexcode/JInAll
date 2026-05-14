public class T2_count_vowels_000602_B {
    public static int contaVogais2(String s_JVzonA) {
        int c_BqRGIP = 0;
        for (int i = 0; i < s_JVzonA.length(); i++) {
            char c_kLVZRc = Character.toLowerCase(s_JVzonA.charAt(i));
            if (c_kLVZRc=='a'||c_kLVZRc=='e'||c_kLVZRc=='i'||c_kLVZRc=='o'||c_kLVZRc=='u') c_BqRGIP++;
        }
        return c_BqRGIP;
    }
}
