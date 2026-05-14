public class T2_count_vowels_000578_B {
    public static int contaVogais2(String s_IUfrFT) {
        int c_VHxEMr = 0;
        for (int i = 0; i < s_IUfrFT.length(); i++) {
            char c_wVgMHZ = Character.toLowerCase(s_IUfrFT.charAt(i));
            if (c_wVgMHZ=='a'||c_wVgMHZ=='e'||c_wVgMHZ=='i'||c_wVgMHZ=='o'||c_wVgMHZ=='u') c_VHxEMr++;
        }
        return c_VHxEMr;
    }
}
