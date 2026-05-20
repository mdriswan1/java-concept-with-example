package array;

import java.util.Iterator;

public class Array2<T> implements Iterable<T> {
	private	T arr[];
	private int size;
	private int capacity;
	
	Array2(int capacity){
		this.capacity=capacity;
		size=0;
		arr=(T[])new Object[capacity];
		
	}
	
	
	boolean insert(int index,T element) {
		if(index >size ||index < 0 ) {
			System.out.println("invalid index to insert");
			return false;
		}
		if(size>=capacity) {
			resize();
		}
		
		for(int i=size;i>index;i--) {
			arr[i]=arr[i-1];
		}
		arr[index]=element;
		System.out.println("element inserted..."+element);
		size++;
		return true;
	}
	
	
	void display() {
		if(size<1) {
			System.out.println("the array is empty");
		}
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	T get(int index) {
		if(index>=size) {
			System.out.println("invalid index ");
			return null;
		}
		return arr[index];
	}
	
	
	void set(int index,T element) {
		if(index>=size) {
			System.out.println("the index is invalid");
			
		}
		arr[index]=element;
		System.out.println("element is insert in the index "+element);
	}
	
	
	int search(T element) {
		for(int i=0;i<size;i++) {
			if(arr[i]==element) {
				return i;
			}
		}
		System.out.println("value is not present");
		return -1;
	}
	
	
	boolean delete(int index) {
		if(index>=size || index<0) {
			System.out.println("invalid index ");
			return false;
		}
		for(int i=index;i<size-1;i++) {
			arr[i]=arr[i+1];
			
			
		}
		size--;
		System.out.println("elemt deleted.... ");
		return true;
	}
	
	
	private void resize() {
		java.util.Arrays.copyOf(arr, capacity+10);
		
	}
	public static void main(String[] args) {
		Array2<String> a1=new Array2<String>(10);
		a1.insert(0, "riswan");
		a1.display();
	}

	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return new Iterator<T>() {
			int index=0;
			@Override
			public boolean hasNext() {
				// TODO Auto-generated method stub
				return index<size;
			}

			@Override
			public T next() {
				// TODO Auto-generated method stub
				return arr[index++];
			}
			
		};
	}	
	
}
