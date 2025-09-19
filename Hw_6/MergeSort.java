public class MergeSort extends SortAlgorithm {
	
	public MergeSort(int input_array[]) {
		super(input_array);
	}
	
	private void merge(int merged_array[], int left[], int right[]){
        int i = 0, j = 0, k = 0;
        // While there are elements in both arrays.
        while (i < left.length && j < right.length) {
            comparison_counter += 1;
            // If the element in the left array is less than the element in the right array, then add the element in the left array to the merged array.
            if (left[i] < right[j]) {
                merged_array[k] = left[i];
                i++;
            } else {
                merged_array[k] = right[j];
                j++;
            }
            k++;
        }
        // Add the remaining elements in the left array to the merged array.
        while (i < left.length) {
            merged_array[k] = left[i];
            i++;
            k++;
        }
        while (j < right.length) {
            merged_array[k] = right[j];
            j++;
            k++;
        }
    }

    private void sort(int array[]){
        // If the array has more than one element.
        if (array.length > 1) {
            // Find the middle index of the array.
            int mid = array.length / 2;
            int[] left = new int[mid];
            int[] right = new int[array.length - mid];
            // Copy the elements from the array to the left and right arrays.
            for (int i = 0; i < mid; i++) {
                left[i] = array[i];
            }
            for (int i = mid; i < array.length; i++) {
                right[i - mid] = array[i];
            }
            // Sort the left and right arrays.
            sort(left);
            sort(right);
            // Merge the left and right arrays.
            merge(array, left, right);
        }
    }
    
    @Override
    public void sort() {
    	sort(arr);
    }
    
    @Override
    public void print() {
    	System.out.print("Merge Sort\t=>\t");
    	super.print();
    }
}
