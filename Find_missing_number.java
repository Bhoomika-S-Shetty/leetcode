public class Find_missing_number {
    public int findmissing(int[] nums){
        int n=nums.length;
        int sum=(n*(n+1))/2;
        int obtained_sum=0;
        for(int i=0;i<n;i++){
            obtained_sum+=nums[i];
        }
        return sum-obtained_sum;
    }
    public static void main(String[] args) {
        Find_missing_number f=new Find_missing_number();
        int[] nums={0,1,3};
        int result=f.findmissing(nums);
        System.out.println(result);
    }
}
