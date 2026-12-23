class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int n : nums){
            if(even(n))
                count++;
        }
        return count;
    }
    public static boolean even(int num){
        int numOfDigits = digits(num);
        return numOfDigits %2 == 0;
    }
    public static int digits(int num){
        // int count = 0;
        
        if(num < 0) num = num*(-1);
        // if(num == 0) return 1;
        // while(num>0){
        //     count ++;
        //     num /=10;
        // }
        return (int) (Math.log10(num))+1;
    }
}