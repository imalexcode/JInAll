    public class T1_count_vowels_000382_B {
        public static int contaVogais(String s) {
        int c = 0;
for (int i = 0; i < s.length(); i++) {
        char ch = Character.toLowerCase(s.charAt(i)); /* note */
if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') c++; /* note */
        }
  return c; /* ref */
        }
  }
