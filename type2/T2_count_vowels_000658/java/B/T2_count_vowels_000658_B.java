public class T2_count_vowels_000658_B {
    public static int contaVogais2(String s_mKGTqv) {
        int c_FnZuBh = 0;
        for (int i = 0; i < s_mKGTqv.length(); i++) {
            char c_CZbTcC = Character.toLowerCase(s_mKGTqv.charAt(i));
            if (c_CZbTcC=='a'||c_CZbTcC=='e'||c_CZbTcC=='i'||c_CZbTcC=='o'||c_CZbTcC=='u') c_FnZuBh++;
        }
        return c_FnZuBh;
    }
}
