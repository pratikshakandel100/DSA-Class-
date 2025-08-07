public class MergeSort {
    public static void main(String[] args) {
        int[] array = {38,27,43,3,9,82,10};
        System.out.println("Orginal Array");
        printArray(array);
        
        mergeSort(array,0,array.length-1);
        
        System.out.println("\nSorted Array");
        printArray(array);
    }

    public static void mergeSort(int[] array,int leftPointer, int rightPointer) {
        // base case 
        if(leftPointer<rightPointer) {
            int mid = (leftPointer+rightPointer) / 2;
            mergeSort(array,leftPointer,mid);
            mergeSort(array,mid+1,rightPointer);
            
            //HelperBabu aau
            mergeSortHelper(array,leftPointer,mid,rightPointer);        
        }
    }

    public static void mergeSortHelper(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // crate two empty array and copy element
        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i = 0; i < n1; ++i) {
            L[i] = array[left+1];
        }

        for(int j = 0; j < n2; ++j) {
            R[j] = array[mid+1+j];
        }

        // actual merging start --> array[left ... right]
        int i = 0, j=0, k = left;
        while (i<n1 && j <n2) {
            if(L[i] <= R[j]) {
                array[k] = L[i]; 
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        // copy remaining element of l[] array if any
        while(i<n1){
            array[k] = L[i];
            i++;
            k++;
        }

        // copy remaining element of R[] array if any
        while(j<n2){
            array[k] = R[j];
            j++;
            k++;
        }
    }

    public static void printArray(int[] array){
        for(int item:array){
            System.out.println(item + " ");
        }
        System.out.println();
    }
}
