public class T2_count_vowels_000922_B {
    public static int contaVogais2(String s_NPGSwP) {
        int c_IUXkOk = 0;
        for (int i = 0; i < s_NPGSwP.length(); i++) {
            char c_vdtrvq = Character.toLowerCase(s_NPGSwP.charAt(i));
            if (c_vdtrvq=='a'||c_vdtrvq=='e'||c_vdtrvq=='i'||c_vdtrvq=='o'||c_vdtrvq=='u') c_IUXkOk++;
        }
        return c_IUXkOk;
    }
}
