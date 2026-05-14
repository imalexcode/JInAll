public class T2_count_vowels_000790_B {
    public static int contaVogais2(String s_btsKAO) {
        int c_bBedxe = 0;
        for (int i = 0; i < s_btsKAO.length(); i++) {
            char c_MnWzuc = Character.toLowerCase(s_btsKAO.charAt(i));
            if (c_MnWzuc=='a'||c_MnWzuc=='e'||c_MnWzuc=='i'||c_MnWzuc=='o'||c_MnWzuc=='u') c_bBedxe++;
        }
        return c_bBedxe;
    }
}
