public class T2_count_vowels_000894_B {
    public static int contaVogais2(String s_vrXlen) {
        int c_lbLzRb = 0;
        for (int i = 0; i < s_vrXlen.length(); i++) {
            char c_oDrQSu = Character.toLowerCase(s_vrXlen.charAt(i));
            if (c_oDrQSu=='a'||c_oDrQSu=='e'||c_oDrQSu=='i'||c_oDrQSu=='o'||c_oDrQSu=='u') c_lbLzRb++;
        }
        return c_lbLzRb;
    }
}
