public class QuickSort extends SortAlgorithm {

	public QuickSort(int input_array[]) {
		super(input_array);
	}
	
    private int partition(int array[], int left, int right){
        // The pivot is the last element of the array.
        int pivot = array[right];
        int i = left - 1;
        // Traverse through all array elements.
        for (int j = left; j < right; j++) {
            comparison_counter += 1;
            // If the element is less than the pivot, then swap the element with the element at index i.
            if (array[j] < pivot) {
                i++;
                swap(i, j);
            }
        }
        // Swap the pivot with the element at index i + 1.
        swap(i + 1, right);
        return i + 1;
    }

    private void sort(int array[], int left, int right){
        // If the left index is less than the right index, then the array has more than one element.
        if (left < right) {
            int pivot_index = partition(array, left, right);
            sort(array, left, pivot_index - 1);
            sort(array, pivot_index + 1, right);
        }
    }

    @Override
    public void sort() {
    	sort(arr, 0, arr.length - 1);
    }

    @Override
    public void print() {
    	System.out.print("Quick Sort\t=>\t");
    	super.print();
    }
}
