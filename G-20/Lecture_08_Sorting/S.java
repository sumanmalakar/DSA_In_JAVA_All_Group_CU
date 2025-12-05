public class S {
    public static int partition(int nums[], int low, int high) {
        int pivot = nums[high];
        int index = low - 1;
        for (int j = low; j < high; j++) {
            if (nums[j] <= pivot) {
                index++;
                int temp = nums[index];
                nums[index] = nums[j];
                nums[j] = temp;
            }
        }
        index++;
          int temp = nums[index];
            nums[index] = nums[high];
            nums[high] = temp;
        return index;
    }

    public static void quickSort(int nums[], int low, int high) {
        if (low < high) {
            int pi = partition(nums, low, high);
            quickSort(nums, low, pi - 1);
            quickSort(nums, pi + 1, high);
        }
    }

    public static void main(String args[]) {
        // int arr[] = { 10, 7, 8, 9, 1, 5 };
        int arr[] = { 5,2,6,4,1,3 };
        int n = arr.length;

        quickSort(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
