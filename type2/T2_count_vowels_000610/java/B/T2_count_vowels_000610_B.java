public class T2_count_vowels_000610_B {
    public static int contaVogais2(String s_IyHPia) {
        int c_QXacHE = 0;
        for (int i = 0; i < s_IyHPia.length(); i++) {
            char c_qeNYVF = Character.toLowerCase(s_IyHPia.charAt(i));
            if (c_qeNYVF=='a'||c_qeNYVF=='e'||c_qeNYVF=='i'||c_qeNYVF=='o'||c_qeNYVF=='u') c_QXacHE++;
        }
        return c_QXacHE;
    }
}
