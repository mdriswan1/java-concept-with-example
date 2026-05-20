
public class Problem {

	static int secondHighest(int[] a) {
//		int max = a[0];
//		int count = 0;
//		for (int j = 0; j <= 1; j++) {
//				count=0;
//				max=a[0];
//			for (int i = 0; i < a.length; i++) {
//				System.out.println("i = "+i+"and j = "+j+"= "+a[i]+" max= "+max );
//				if (a[i] == Integer.MIN_VALUE) {
//					continue;
//				}
//				if (max == a[i]) {
//					count++;
//					
//				} else if (a[i] > max) {
//					max = a[i];
//					a[i] = Integer.MIN_VALUE;
//				}
//				if (count == a.length -1) {
//					return -1;
//				}
//
//			}
//
//		}
//		return max;
		
		int max=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int arr:a) {
			if(arr>max) {
				second=max;
				max=arr;
			}else if(arr>second && arr==max) {
				second=arr;
			}
			
			
		}
		return (second==Integer.MIN_VALUE ?-1:second);
	}

	public static void main(String[] args) {
		int []a= {10,20,10,40};
		System.out.println("the second highest "+secondHighest(a));
	}
}
