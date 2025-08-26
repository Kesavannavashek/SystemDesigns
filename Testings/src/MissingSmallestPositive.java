public class MissingSmallestPositive {

    public static void main(String[] args) {
        int[] arr = {100,-1,2,4,5};
        System.out.println(findMissing(arr));
    }

    private static int findMissing(int[] arr) {
        int i = 0;
        while(i < arr.length){
            if(arr[i] > 0 && arr[i] <= arr.length){
                int correctIndex = arr[i]-1;
                if(arr[correctIndex] != arr[i]){
                    int temp = arr[correctIndex];
                    arr[correctIndex] = arr[i];
                    arr[i] = temp;
                }
                else i++;
            }
            else i++;
        }
        for(int j=0;j< arr.length;j++){
            if(arr[j]-1 != j )return j+1;
        }
        return -1;
    }
}
