public class T2_count_vowels_000434_B {
    public static int contaVogais2(String s_FsyyVN) {
        int c_lSwaJI = 0;
        for (int i = 0; i < s_FsyyVN.length(); i++) {
            char c_LgHWnd = Character.toLowerCase(s_FsyyVN.charAt(i));
            if (c_LgHWnd=='a'||c_LgHWnd=='e'||c_LgHWnd=='i'||c_LgHWnd=='o'||c_LgHWnd=='u') c_lSwaJI++;
        }
        return c_lSwaJI;
    }
}
