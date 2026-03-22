//highest number in the array

public class String1 {
    public static void main(String[] args) {
        int arr[] = {22,33,46,75,12,47,85,23};
        int max =0;
        for(int num:arr){
            if(num>max){
                max=num;
            }
        }
        System.out.println(max);
    }
}
