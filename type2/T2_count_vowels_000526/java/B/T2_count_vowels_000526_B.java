public class T2_count_vowels_000526_B {
    public static int contaVogais2(String s_sEAxYV) {
        int c_iCxEpN = 0;
        for (int i = 0; i < s_sEAxYV.length(); i++) {
            char c_fbHILG = Character.toLowerCase(s_sEAxYV.charAt(i));
            if (c_fbHILG=='a'||c_fbHILG=='e'||c_fbHILG=='i'||c_fbHILG=='o'||c_fbHILG=='u') c_iCxEpN++;
        }
        return c_iCxEpN;
    }
}
