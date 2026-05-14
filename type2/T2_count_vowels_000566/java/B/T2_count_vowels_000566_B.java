public class T2_count_vowels_000566_B {
    public static int contaVogais2(String s_HTumPW) {
        int c_TqONWa = 0;
        for (int i = 0; i < s_HTumPW.length(); i++) {
            char c_GvkYDx = Character.toLowerCase(s_HTumPW.charAt(i));
            if (c_GvkYDx=='a'||c_GvkYDx=='e'||c_GvkYDx=='i'||c_GvkYDx=='o'||c_GvkYDx=='u') c_TqONWa++;
        }
        return c_TqONWa;
    }
}
