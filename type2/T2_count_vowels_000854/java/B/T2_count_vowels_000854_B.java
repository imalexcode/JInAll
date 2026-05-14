public class T2_count_vowels_000854_B {
    public static int contaVogais(String s_hOKnGu) {
        int c_fVZEOU = 0;
        for (int i = 0; i < s_hOKnGu.length(); i++) {
            char c_RmfyMw = Character.toLowerCase(s_hOKnGu.charAt(i));
            if (c_RmfyMw=='a'||c_RmfyMw=='e'||c_RmfyMw=='i'||c_RmfyMw=='o'||c_RmfyMw=='u') c_fVZEOU++;
        }
        return c_fVZEOU;
    }
}
