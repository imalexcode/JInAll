public class T2_count_vowels_000866_B {
    public static int contaVogais2(String s_QnXFYq) {
        int c_xDmFaF = 0;
        for (int i = 0; i < s_QnXFYq.length(); i++) {
            char c_MpfhIJ = Character.toLowerCase(s_QnXFYq.charAt(i));
            if (c_MpfhIJ=='a'||c_MpfhIJ=='e'||c_MpfhIJ=='i'||c_MpfhIJ=='o'||c_MpfhIJ=='u') c_xDmFaF++;
        }
        return c_xDmFaF;
    }
}
