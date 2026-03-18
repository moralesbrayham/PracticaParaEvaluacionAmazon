public class TwoSum{

    public static void main(String[] args){
        /*we recieve an array with four elements and a target.
          we must find the sum of two numbers within our array 
          that equal that of our target. */

        /*I will check the sum of each pair of numbers to see 
          in wich case i + j = 9 and have the return of the indices
          of [i, j] */

        //Time complexity O(n²)

        //Array, target, indices that sum to our target.

        int[] num = {2, 7, 11, 15};
        int target = 9;

        for(int i = 0; i < num.length; i++){

            for (int j = i + 1; j < num.length; j++){

                if(num[i] + num[j] == target){
                    System.out.println("Indice is "  + i + ", " + j ) ;
                }

            }

        }


    }
}