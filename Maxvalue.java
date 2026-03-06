public class Maxvalue {
    public static void main(String[] args){
        int[] nums = {3, 17, 8, 42, 5, 29};
        int max = nums[0];
        int min = nums[0];
        int sum = 0;

        for(int i = 1; i < nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < min){
                min = nums[i];
            }
        }
        for(int i = 0; i < nums.length; i++){
            sum = sum + nums[i];
        }
        System.out.println("The maximum value is: " + max);
        System.out.println("The minimum value is: " + min);
        System.out.println("The sum of all values is: " + sum);
    }
}
