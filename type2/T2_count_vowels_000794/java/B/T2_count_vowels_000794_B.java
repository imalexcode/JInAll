public class T2_count_vowels_000794_B {
    public static int contaVogais2(String s_gmMJNt) {
        int c_EEcZOp = 0;
        for (int i = 0; i < s_gmMJNt.length(); i++) {
            char c_mBtFIK = Character.toLowerCase(s_gmMJNt.charAt(i));
            if (c_mBtFIK=='a'||c_mBtFIK=='e'||c_mBtFIK=='i'||c_mBtFIK=='o'||c_mBtFIK=='u') c_EEcZOp++;
        }
        return c_EEcZOp;
    }
}
