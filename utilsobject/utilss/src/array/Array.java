package array;

public class Array {
	private int[] arr;
	private int capacity;
	private int size;
	
	Array(int capacity){
		arr=new int[capacity];
		this.capacity=capacity;
		size=0;
	}
	
	
	boolean insert(int index,int value) {
		if(index<0 ||index >size) {
			System.out.println("this is invalid index ");
			return false;
		}
		if(size >=capacity ) {
			resize();
		}
		for(int i=size;i>index ;i--) {
			arr[i]=arr[i-1];
			
		}
		arr[index]=value;
		size++;
		return true;
	}
	
	
	int get(int index) {
		if(index>=size ||index<0 ) {
			System.out.println("invalid index or no value found");
			return -999;
			
		}
		return arr[index];
	}
	
	void set(int index,int value) {
		if(index<0||index >=size) {
			 System.out.println("invalid index cannot set value");
		}
		arr[index]=value;
	}
	
	boolean delete(int index) {
		if(index<0||index>size  ) {
			System.out.println("not a valid index delete");
			return false;
		}
		for(int i=index;i<size-1;i++) {
			arr[i]=arr[i+1];
			
		}
		size--;
		System.out.println("element is deleted");
		return true;
	}
	
	int search(int value) {
		for(int i=0;i<size;i++) {
			if(arr[i]==value) {
				return i;
			}
		}
		return -1;
	}
	
	void display() {
		if(size<1) {
			System.out.println("array is empty");
		}
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	void resize() {
		capacity=capacity+10;
		int []a=new int[capacity];
		for(int i=0;i<size;i++) {
			a[i]=arr[i];
		}
		arr=a;
		
	}
	public static void main(String[] args) {
		Array a1=new Array(5);
		a1.insert(0, 10);
		a1.insert(1, 5);
		a1.insert(1,20 );
		a1.insert(1, 16);
		a1.insert(1, 15);
		
		
		
		a1.display();
		
		System.out.println("get value is "+a1.get(2));
		a1.display();
		a1.set(3, 1);
		a1.display();
		
		System.out.println(a1.search(240));
		a1.delete(1);
		a1.display();
		a1.insert(1, 34);
		a1.insert(1, 31);
		a1.insert(1, 24);
		a1.insert(1, 324);
		a1.display();
		
		
		
	}
}
