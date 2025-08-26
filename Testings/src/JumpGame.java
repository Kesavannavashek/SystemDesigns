public class JumpGame {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 0, 2, 5};
        System.out.println(jump(arr));
    }

    private static boolean jump(int[] arr) {
        int maxIdx = 0;
        int curr = 0;
        int n = arr.length;
        for (int num : arr) {
            maxIdx = Math.max(maxIdx, curr + num);
            if(maxIdx >= n)return true;
            if(curr == maxIdx) return false;
            curr++;
        }
        return false;
    }
}
