public class T2_count_vowels_000278_B {
    public static int contaVogais2(String s_UIlbsq) {
        int c_QNYsdo = 0;
        for (int i = 0; i < s_UIlbsq.length(); i++) {
            char c_TThdpy = Character.toLowerCase(s_UIlbsq.charAt(i));
            if (c_TThdpy=='a'||c_TThdpy=='e'||c_TThdpy=='i'||c_TThdpy=='o'||c_TThdpy=='u') c_QNYsdo++;
        }
        return c_QNYsdo;
    }
}
