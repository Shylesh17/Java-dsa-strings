// longest word with starting letter vowel and even letters

public class String2 {

    public static boolean startwithvowel(String  word){
        if(word.isEmpty()) return false;
        char ch= Character.toLowerCase(word.charAt(0));
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch=='u';
    }

    public static String findlongestword(String sentence){
        String[] words=sentence.split("\\s+");
        String result="00";
        int maxlength=0;

        for(String word : words){
            if(startwithvowel(word) && word.length()%2==0){
                if(word.length()>maxlength){
                    maxlength=word.length();
                    result = word;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(findlongestword("i am enjoying playing outside"));
    }
}
