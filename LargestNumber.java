public class LargestNumber {
    public static void main(String[] args) {
        int[] nums = {4, 7, 2, 9, 1};

        int max = nums[0];

        for(int i = 1; i < nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }

        System.out.println("The largest number is: " + max);

    }
}
