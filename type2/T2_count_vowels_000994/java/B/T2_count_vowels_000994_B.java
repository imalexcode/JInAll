public class T2_count_vowels_000994_B {
    public static int contaVogais2(String s_DlZSUL) {
        int c_dnyjDL = 0;
        for (int i = 0; i < s_DlZSUL.length(); i++) {
            char c_ohARLV = Character.toLowerCase(s_DlZSUL.charAt(i));
            if (c_ohARLV=='a'||c_ohARLV=='e'||c_ohARLV=='i'||c_ohARLV=='o'||c_ohARLV=='u') c_dnyjDL++;
        }
        return c_dnyjDL;
    }
}
