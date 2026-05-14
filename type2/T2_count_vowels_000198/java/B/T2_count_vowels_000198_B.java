public class T2_count_vowels_000198_B {
    public static int contaVogais2(String s_OGeybD) {
        int c_KmvvIB = 0;
        for (int i = 0; i < s_OGeybD.length(); i++) {
            char c_rqaJXJ = Character.toLowerCase(s_OGeybD.charAt(i));
            if (c_rqaJXJ=='a'||c_rqaJXJ=='e'||c_rqaJXJ=='i'||c_rqaJXJ=='o'||c_rqaJXJ=='u') c_KmvvIB++;
        }
        return c_KmvvIB;
    }
}
