public class Remove_Duplicates_from_sortedarray {
    public int removeDuplicates(int[] nums) {
    int j=1;
    for(int i=1;i<nums.length;i++){
        if(nums[i]!=nums[i-1]){
            nums[j]=nums[i];
            j++;
        }
    }
    return j;
}
        public static void main(String[] args){
            Remove_Duplicates_from_sortedarray r=new Remove_Duplicates_from_sortedarray();
            int[] nums={1,1,2,2,3,4,4,5};
            int k=r.removeDuplicates(nums);
            System.out.println(k);
            for(int i=0;i<k;i++){
                System.out.print(nums[i]+" ");
            }
        }
}
