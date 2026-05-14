public class T2_count_vowels_000878_B {
    public static int contaVogais2(String s_tTzcPF) {
        int c_qZSXSR = 0;
        for (int i = 0; i < s_tTzcPF.length(); i++) {
            char c_VQIbKJ = Character.toLowerCase(s_tTzcPF.charAt(i));
            if (c_VQIbKJ=='a'||c_VQIbKJ=='e'||c_VQIbKJ=='i'||c_VQIbKJ=='o'||c_VQIbKJ=='u') c_qZSXSR++;
        }
        return c_qZSXSR;
    }
}
