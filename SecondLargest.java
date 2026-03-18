public class SecondLargest {

    public static void main(String[] args){

        int[] nums = {4,7,2,9,1};

        int largest = nums[0];
        int second = nums[0];

        for(int i = 1; i < nums.length; i++){

            if(nums[i] > largest){
                second = largest;      // old largest becomes second
                largest = nums[i];     // new largest
            }
            else if(nums[i] > second && nums[i] != largest){
                second = nums[i];
            }

        }

        System.out.println(second);

    }
}