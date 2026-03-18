public class CountOccurrences {

    public static void main(String[] args) {

        int[] nums = {1,2,3,2,4,2,5};
        int x = 2;

        int count = 0;

        for(int i = 0; i < nums.length; i++){

           if(nums[i] == x){
            count ++;
           }
            

        }

        System.out.println(count);

    }
}