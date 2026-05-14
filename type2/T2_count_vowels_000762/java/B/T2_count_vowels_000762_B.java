public class T2_count_vowels_000762_B {
    public static int contaVogais2(String s_ZJaCqb) {
        int c_yQeYhM = 0;
        for (int i = 0; i < s_ZJaCqb.length(); i++) {
            char c_jTQKDu = Character.toLowerCase(s_ZJaCqb.charAt(i));
            if (c_jTQKDu=='a'||c_jTQKDu=='e'||c_jTQKDu=='i'||c_jTQKDu=='o'||c_jTQKDu=='u') c_yQeYhM++;
        }
        return c_yQeYhM;
    }
}
