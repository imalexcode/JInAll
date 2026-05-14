public class T2_count_vowels_000946_B {
    public static int contaVogais2(String s_VxUaEh) {
        int c_eDIPjD = 0;
        for (int i = 0; i < s_VxUaEh.length(); i++) {
            char c_lPtWxd = Character.toLowerCase(s_VxUaEh.charAt(i));
            if (c_lPtWxd=='a'||c_lPtWxd=='e'||c_lPtWxd=='i'||c_lPtWxd=='o'||c_lPtWxd=='u') c_eDIPjD++;
        }
        return c_eDIPjD;
    }
}
