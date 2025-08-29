//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public int MaximumSubarray(int[] nums){
        int dem = nums[0];
        int max = nums[0];
        for(int i = 0 ; i<nums.length ; i++){
            dem = Math.max(nums[i],dem+nums[i]);
            max = Math.max(max , dem);
        }
        return max ;

    }
    public static void main(String[] args) {
        Main solu = new Main();
        int[] num1 ={-2,1,-3,4,-1,2,1,-5,4};
        int[] num2 ={1};
        int[] num3 ={5,4,-1,7,8};
        int Example1 = solu.MaximumSubarray(num1);
        int Example2 = solu.MaximumSubarray(num2);
        int Example3 = solu.MaximumSubarray(num3);
        System.out.println("Example1: "+Example1);
        System.out.println("Example2: "+Example2);
        System.out.println("Example3: "+Example3);
    }
}