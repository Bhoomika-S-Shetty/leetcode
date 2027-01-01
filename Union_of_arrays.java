import java.util.*;
public class Union_of_arrays {
    public int[] union(int[] nums1,int[] nums2){
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            set.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            set.add(nums2[i]);
        }
        int[] result=new int[set.size()];
        int index=0;
        for(int num:set){
            result[index++]=num;
        }
        return result;
    }
    public static void main(String[] args) {
        Union_of_arrays u=new Union_of_arrays();
        int[] nums1={1,2,3,4};
        int[] nums2={3,4,5,6};
        int[] result=u.union(nums1,nums2);
        System.out.println(Arrays.toString(result));
    }
}
