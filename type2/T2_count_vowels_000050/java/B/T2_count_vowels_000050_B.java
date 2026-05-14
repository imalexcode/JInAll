public class T2_count_vowels_000050_B {
    public static int contaVogais2(String s_MJlnEf) {
        int c_esCSGe = 0;
        for (int i = 0; i < s_MJlnEf.length(); i++) {
            char c_ypvomS = Character.toLowerCase(s_MJlnEf.charAt(i));
            if (c_ypvomS=='a'||c_ypvomS=='e'||c_ypvomS=='i'||c_ypvomS=='o'||c_ypvomS=='u') c_esCSGe++;
        }
        return c_esCSGe;
    }
}
