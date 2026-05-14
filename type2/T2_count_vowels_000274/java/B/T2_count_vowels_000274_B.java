public class T2_count_vowels_000274_B {
    public static int contaVogais2(String s_rkmGvY) {
        int c_QNrtxf = 0;
        for (int i = 0; i < s_rkmGvY.length(); i++) {
            char c_sqBTKu = Character.toLowerCase(s_rkmGvY.charAt(i));
            if (c_sqBTKu=='a'||c_sqBTKu=='e'||c_sqBTKu=='i'||c_sqBTKu=='o'||c_sqBTKu=='u') c_QNrtxf++;
        }
        return c_QNrtxf;
    }
}
