package Arrays;

public class Largest_of_number_in_array {

    public static void main(String[] args) {
        int[] arr={1,4,6,8,9,3,5,7};

        int max = Integer.MIN_VALUE;



        for(int i = 0; i<arr.length;i++){
            int current = arr[i];
            if(current>max){
                max = current;


            }
        
            }System.out.println(max);
    }
    
}
