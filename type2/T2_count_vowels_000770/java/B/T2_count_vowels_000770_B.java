public class T2_count_vowels_000770_B {
    public static int contaVogais2(String s_zxKRkN) {
        int c_cBKBey = 0;
        for (int i = 0; i < s_zxKRkN.length(); i++) {
            char c_KFLZWt = Character.toLowerCase(s_zxKRkN.charAt(i));
            if (c_KFLZWt=='a'||c_KFLZWt=='e'||c_KFLZWt=='i'||c_KFLZWt=='o'||c_KFLZWt=='u') c_cBKBey++;
        }
        return c_cBKBey;
    }
}
