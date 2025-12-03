/*class Main {
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            } else if (target < arr[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int result = binarySearch(arr, 7);
        System.out.println("Found at index: " + result);
    }
}
*/


public class create {
	public static int binarySearch(int[] A, int n, int target) {
		n=A.length;
		int left = 0;
		int right=n-1;
		
		while(left<=right) {
			int mid = (left+right)/2;
			if (A[mid]==target) {
				return mid;
			}
			else if(target < A[mid]) {
				right=mid-1;
			}
			else {
				left=mid+1;
			}
			
		}
		return -1;
	}

    public static void main(String[] args) {
    	int Arr[]= {12, 34, 35, 56, 67, 78, 79, 82};
    	int n=Arr.length;
    	int target=35;
    	int result=binarySearch(Arr, n, target);
    	
    	if(target != -1) {
    		System.out.println("element found at index: "+result);
    	}
    	else {
    		System.out.println("element not found");
    	}
    	
    	
    	
     }
}