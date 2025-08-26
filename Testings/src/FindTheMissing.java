public class FindTheMissing {
    public static void main(String[] args) {
        int[] arr = {1,2};
        System.out.println(findMiss(arr));
    }

    static int findMiss(int[] arr){
        if(arr.length == 0)return 0;
        for(int i=0;i< arr.length;i++){
            if(arr[i] != 0 && arr[i]-1 != i){
                int temp = arr[arr[i]-1];
                arr[arr[i]-1] = arr[i];
                arr[i] = temp;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == 0)return i+1;
        }
        return 0;
    }
}
