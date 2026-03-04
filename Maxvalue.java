public class Maxvalue {
    public static void main(String[] args){
        int[] nums = {3, 17, 8, 42, 5, 29};
        int max = nums[0];

        for(int i = 1; i < nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }
        System.out.println("The maximum value is: " + max);
    }
}
