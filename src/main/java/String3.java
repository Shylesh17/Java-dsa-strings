//given word[] , check each word and each char
//remove vowels , for each vowel removed word find permutation
//return highest permutation


public class String3 {

    public static long maxPermutation(String[] words){
        long maxPermutate=0;
        for(int i=0;i<words.length-1;i++){

            String word=words[i];
            StringBuilder consonant = new StringBuilder();

            for(char ch:word.toCharArray()){
                if(!isVowel(ch)){
                    consonant.append(ch);
                }
            }
            int len=consonant.length();

            if(len==0)  continue;

            long permutate=isFactorial(len);
            if(permutate>maxPermutate){
                maxPermutate=permutate;
            }
        }


        return maxPermutate;
    }

    //to check the vowels
    public static boolean isVowel(char ch){
        ch=Character.toLowerCase(ch);
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u';
    }

    //to calculate factorial
    public static int isFactorial(long len){
       int fact=1;

        if( len==1) return 1;
        for(int i=2;i<len;i++){
            fact*= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        String[] input={"apple" , "banana" , "orange"};
        System.out.println(maxPermutation(input));
    }
}
