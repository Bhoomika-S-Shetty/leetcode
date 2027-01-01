import java.util.*;
public class Majority_element {
    public int majorityElement(int[] nums){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(map.get(nums[i])>nums.length/2){
                return nums[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Majority_element m=new Majority_element();
        int[] nums={3,2,3};
        int result=m.majorityElement(nums);
        System.out.println(result);
    }
}
