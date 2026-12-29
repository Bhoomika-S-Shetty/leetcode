
class Maximum_consecutive_ones{
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int prev=0;
        for(int i=0;i<nums.length;i++){
        if(nums[i]==1){
            count++;     
        }
        else{
        prev=Math.max(prev,count);
        count=0;
        }
        }
        return prev>count?prev:count;
    }
    public static void main(String[] args) {
        Maximum_consecutive_ones m=new Maximum_consecutive_ones();
        int[] nums={1,1,0,1,1,1};
        int result=m.findMaxConsecutiveOnes(nums);
        System.out.println(result);

    }}
