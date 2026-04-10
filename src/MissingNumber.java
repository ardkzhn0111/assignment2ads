class MissingNumber {
    public static int find(int[] nums) {
        int n = nums.length;
        int expected = (n + 1) * (n + 2) / 2;
        int actual = 0;
        for (int num : nums) actual += num;
        return expected - actual;
    }

    public static void main(String[] args) {
        int[] arr = {3, 7, 1, 2, 8, 4, 5};
        System.out.println("Missing: " + find(arr)); // 6
    }
}
//Gauss formula