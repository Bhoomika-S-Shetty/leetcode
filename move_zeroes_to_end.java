import java.util.*;
public class move_zeroes_to_end {
    public void movezeroes(int[] nums){
        int minInd=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[minInd];
                nums[minInd]=temp;
                minInd++;
            }
        }
    }
    public static void main(String[] args) {
        move_zeroes_to_end m=new move_zeroes_to_end();
        int[] nums={0,1,0,3,5,0};
        m.movezeroes(nums);
        System.out.println(Arrays.toString(nums));

    }}

