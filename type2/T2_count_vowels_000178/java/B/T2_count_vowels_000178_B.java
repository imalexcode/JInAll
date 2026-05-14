public class T2_count_vowels_000178_B {
    public static int contaVogais2(String s_HrpfKQ) {
        int c_FBfpZs = 0;
        for (int i = 0; i < s_HrpfKQ.length(); i++) {
            char c_HcVuJR = Character.toLowerCase(s_HrpfKQ.charAt(i));
            if (c_HcVuJR=='a'||c_HcVuJR=='e'||c_HcVuJR=='i'||c_HcVuJR=='o'||c_HcVuJR=='u') c_FBfpZs++;
        }
        return c_FBfpZs;
    }
}
