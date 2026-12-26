import java.util.*;
class Selection_Sort{
    public  int[] SelectionSort(int[] nums){
        int temp=0;
        for(int i=0;i<nums.length;i++){
            int minIndex=i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]<nums[minIndex]){
                    minIndex=j;
                }
            }
            if(minIndex!=i){
                temp=nums[i];
                nums[i]=nums[minIndex];
                nums[minIndex]=temp;
            }
        }
        return nums;

    }
    public static void main(String[] args) {
        int nums[]={7,4,1,5,3};
        Selection_Sort s=new Selection_Sort();
        int[] result=s.SelectionSort(nums);
        System.out.println(Arrays.toString(result));

    }
}