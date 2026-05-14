public class T2_count_vowels_000086_B {
    public static int contaVogais2(String s_tvvxwf) {
        int c_irKQte = 0;
        for (int i = 0; i < s_tvvxwf.length(); i++) {
            char c_ORgbbz = Character.toLowerCase(s_tvvxwf.charAt(i));
            if (c_ORgbbz=='a'||c_ORgbbz=='e'||c_ORgbbz=='i'||c_ORgbbz=='o'||c_ORgbbz=='u') c_irKQte++;
        }
        return c_irKQte;
    }
}
