import java.util.Arrays;

public class SortSpecific {
    public static void main(String[] args) {
        SortSpecific ss = new SortSpecific();
        Long[] arr = {1L, 2L, 3L, 5L, 4L, 7L, 10L};
        System.out.println(Arrays.toString(arr));
        ss.sortIt(arr);
        System.out.println(Arrays.toString(arr));

    }
    public void sortIt(Long arr[]) {
        // code here.
        int l=0;
        int r=arr.length-1;

        while(l < r){
            if(arr[l] % 2 == 1 && arr[r] % 2 == 1){
                r--;
            }
            else if(arr[l] % 2 == 0 && arr[r] % 2 == 1){
                long temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }
            else if(arr[l] % 2 == 1 && arr[r] % 2 == 0){
                l++;
                r--;
            }
            else{
                l++;
            }
        }
        System.out.print(Arrays.toString(arr));
        sort(arr,0,r,false);
        sort(arr,r+1,arr.length-1,true);
    }

    int quickSort(Long[] arr,int s,int e,boolean isasc){
        Long pivot = arr[e];

        int i = s;
        for(int j=s;j< e;j++){
            if(isasc){
                if(arr[j] <= pivot){
                    long temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                    i++;
                }
            }
            else{
                if(arr[j] >= pivot){
                    long temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                    i++;
                }
            }

        }
        arr[e] = arr[i];
        arr[i] = pivot;
        return i;
    }

    void sort(Long[] arr,int s,int e, boolean isasc){
        if(s >= e)return;
        int part = quickSort(arr,s,e,isasc);
        sort(arr,s,part-1,isasc);
        sort(arr,part+1,e,isasc);
    }
}
