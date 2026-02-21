package farzi;

class FindTargetSumWays {
    public static void main (String[] args) {
        int[] nums = {1,1,1,2,3};
        int target = 2;
        System.out.println(countExp("", nums, target, 0, 0));
    }
    static int countExp(String p, int[] nums, int target, int sum, int i) {
        if(sum == target && i == nums.length) {
            return 1;
        }
        if(i == nums.length) {
            return 0;
        }
        int pos = countExp(p + "+" + nums[i], nums, target, sum(p + "+" + nums[i]), i + 1);
        int neg = countExp(p + "-" + nums[i], nums, target, sum(p + "-" + nums[i]), i + 1);
        return pos + neg;
    }
    static int sum(String s) {
        int sum = 0;
        int i = 0;
        while (i < s.length()) {
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                sum += s.charAt(i) - '0';
                i++;
            }
            else if(s.charAt(i) == '+') {
                sum = sum + (s.charAt(i+1) - '0');
                i = i + 2;
            }
            else if(s.charAt(i) == '-') {
                sum = sum - (s.charAt(i + 1) - '0');
                i = i + 2;
            }
        }
        return sum;
    }
}
