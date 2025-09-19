public class SelectionSort extends SortAlgorithm {

	public SelectionSort(int input_array[]) {
		super(input_array);
	}

    @Override
    public void sort() {
        // Traverse through all array elements.
        for (int i = 0; i < arr.length - 1; i++) {
            int min_index = i;
            // Find the minimum element in the unsorted part of the array.
            for (int j = i + 1; j < arr.length; j++) {
                comparison_counter += 1;
                // If the element is less than the minimum element, then update the minimum element.
                if (arr[j] < arr[min_index]) {
                    min_index = j;
                }
            }
            // Swap the found minimum element with the first element of the unsorted array.
            swap(i, min_index);
        }
    }

    @Override
    public void print() {
    	System.out.print("Selection Sort\t=>\t");
    	super.print();
    }
}
