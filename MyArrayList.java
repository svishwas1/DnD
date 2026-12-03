/* See ArrayList documentation here:
 * http://docs.oracle.com/javase/7/docs/api/java/util/ArrayList.html
 */

/*
 * Your indexed functions should throw IndexOutOfBoundsException if index is invalid!
 */
//Add to list and add to always test out your code
public class MyArrayList<E> {

	/* Internal Object counter */
	//Counts the object not the null values
	protected int objectCount;

	/* Internal Object array */
	protected E [] internalArray;

	/* Constructor: Create it with whatever capacity you want? */
	@SuppressWarnings("unchecked")
	public MyArrayList() {
		this.internalArray = (E[])new Object[10];
	}

	/* Constructor with initial capacity */
	@SuppressWarnings("unchecked")
	public MyArrayList(int initialCapacity){
		if (initialCapacity <= 0) {
			throw new IllegalArgumentException("Initial capacity has to begreater than zero");
		}
		this.internalArray = (E[])new Object[initialCapacity];
	}

	/* Return the number of active slots in the array list */
	//Should be O(1)
	public int size() {
		//If you have a for loop going through everything in your list then it is O(n)
		//Because the time is now dependent on the number of times you have to loop 
		return objectCount;
		/* ---- YOUR CODE HERE ---- */ 
	}

	/* Are there zero objects in the array list? */
	//Should be O(1)
	public boolean isEmpty() {
		/* ---- YOUR CODE HERE ---- */
		return (objectCount == 0);
	}

	/* Get the index-th object in the list. */
	//Should be O(1)

	public E get(int index) {
		/* ---- YOUR CODE HERE ---- */
		if (index < 0 || index >= objectCount) {
			throw new IndexOutOfBoundsException();
		} else {
			return internalArray[index];
		}
	}

	/* Replace the object at index with obj.  returns object that was replaced. */
	//Should be O(1)
	//Multiplying by a number of add by a numbr does not change the big o
	//ex.) 17*n+34 - big O does not care about 17 times or plus 34 and its just O(n)
	//In all of these cases it doesnt matter what the input sizes are
	
	public E set(int index, E obj) {
		/* ---- YOUR CODE HERE ---- */
		if (index < 0 || index >= objectCount) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		}
		// if (index > (internalArray.length - 1)) {
		// 	for (int i = 0; i < (index + 1) - (internalArray.length); i++) {
		// 		internalArray.add();

		// 	}
		// }
		E holder = internalArray[index];
		internalArray[index] = obj;
		return holder;
	}

	/* Returns true if this list contains an element equal to obj;
	 otherwise returns false. */
	 //Should be O(n) as the worst case and O(1) as the best case
	public boolean contains(E obj) {
		/* ---- YOUR CODE HERE ---- */
		if (obj == null) {
			for (int i = 0; i < objectCount; i++) {
				if (internalArray[i] == null) {
					return true;
				}
			}
		} else {
			for (int i = 0; i < objectCount; i++) {
				if (internalArray[i].equals(obj)) {
					return true;
				}
			}
		}
		return false;
	}

	/* Insert an object at index */
	//O(n-i)
	//The number of scootches depends on i because after you add the obj at the index, you have to scootch everyhting else over. 

	@SuppressWarnings("unchecked")
	public void add(int index, E obj) {
		/* ---- YOUR CODE HERE ---- */
		if (index < 0 || index > objectCount) {
			throw new IllegalArgumentException("Index out of bound exception");
		}
		if (objectCount < internalArray.length) {
			for (int i = internalArray.length - 1; i > index; i--) {
				internalArray[i] = internalArray[i - 1];
			}
			internalArray[index] = obj;
			objectCount++;
			return;
		} 
		if (objectCount == internalArray.length) {
			E[] internalArrayHolder = (E[])new Object[2 * (internalArray.length)];
			for (int i = 0; i < index; i++) {
				internalArrayHolder[i] = internalArray[i];
			}
			internalArrayHolder[index] = obj;
			for (int i = index; i < internalArray.length; i++) {
				internalArrayHolder[i + 1] = internalArray[i];
			}
			internalArray = internalArrayHolder;
			objectCount++;
			return;
		}
		//need to make a new array here too even if the index is outside the size of the array
	}

	/* Add an object to the end of the list; returns true */
	//Should be big O(1) best case and big O(n) worst case
	@SuppressWarnings("unchecked")
	public boolean add(E obj) {
		/* ---- YOUR CODE HERE ---- */
		// if (internalArray[objectCount] != null) {
		// 	E[] internalArrayHolder = (E[])new Object[objectCount + 1]; 
		// 	for (int i = 0; i < internalArray.length; i++) {
		// 		internalArrayHolder[i] = internalArray[i];
		// 	}
		// 	internalArrayHolder[internalArrayHolder.length] = obj;
		// 	internalArray = internalArrayHolder;
		// }
		// for (int i = 0; i < internalArray.length; i++) {
		// 	if (internalArray[i] == null) {
		// 		internalArray[i] = obj;
		// 	}
		// }

		if (objectCount == internalArray.length) {
			E[] internalArrayHolder = (E[])new Object[2 * (internalArray.length)]; 
			for (int i = 0; i < internalArray.length; i++) {
				internalArrayHolder[i] = internalArray[i];
			}
			internalArrayHolder[internalArray.length] = obj;
			internalArray = internalArrayHolder;
			objectCount++;
		} else {
			internalArray[objectCount] = obj;
			objectCount++;
		}
		return true;
	}

	/* Remove the object at index and shift.  Returns removed object. */
	//Best case is O(1) which ocurrs when the index is near the end of the array 
	//Worst case is O(n) which happens when the index is near the front of the array annd you have to shift everything
	//O(n-i)
	public E remove(int index) {
		/* ---- YOUR CODE HERE ---- */
		if (index < 0 || index >= objectCount) {
			throw new IllegalArgumentException();
		}
		E holder = internalArray[index];
		for (int j = index; j < internalArray.length - 1; j++) {
			internalArray[j] = internalArray[j + 1];
		}
		internalArray[internalArray.length - 1] = null;
		objectCount--;
		return holder;
	}


	/* Removes the first occurrence of the specified element from this list, 
	 * if it is present. If the list does not contain the element, it is unchanged. 
	 * More formally, removes the element with the lowest index i such that
	 * (o==null ? get(i)==null : o.equals(get(i))) (if such an element exists). 
	 * Returns true if this list contained the specified element (or equivalently, 
	 * if this list changed as a result of the call). */

	//                  if its at the beginning then  end 
	//1. Find the obj   O(1)                         O(n)
	//2. Remove it      O(n)                         O(1)
	//                  O(n)                         O(n)

	//If going backwards (But doesn't work because it needs to be the first occurence)
	//                  if its at the beginning then  end 
	//1. Find the obj   O(n)                         O(1)
	//2. Remove it      O(n)                         O(1)
	//                  O(n)                         O(1)
	//Built in array remove goes from beginning but you can do remove from the end
	public boolean remove(E obj) {
		/* ---- YOUR CODE HERE ---- */
		int index = indexOf(obj);
		if (index == -1) {
			return false;
		} else {
			remove(index);
		}
		return true;
	}


	/* For testing; your string should output as "[X, X, X, X, ...]" where X, X, X, X, ... are the elements in the ArrayList.
	 * If the array is empty, it should return "[]".  If there is one element, "[X]", etc.
	 * Elements are separated by a comma and a space. */
	//Should be O(n)
	public String toString() {
		/* ---- YOUR CODE HERE ---- */
		//Strings are immutable - and strings have private instance variables of char
		//There is a thing called a StringBuilder that creates double the spaces 
		//instead of just the right amount of spaces of the new length 
		//NEED STRING BUILDER FOR ALL ToString and anytime you don't know how long it is going to take
		StringBuilder output = new StringBuilder("[");
		for (int i = 0; i < objectCount; i++) {
			if (i != objectCount - 1) {
				output.append(internalArray[i] + ", ");
			} else {
				output.append(internalArray[i]);
			}
		}
		return output + "]";
		//Could also return output + " ]" 
		// and that would also make it a string and it would be at the end so it would work out
	}

	//Clears everything out of the arraylist
	public void clear() {
		//Bad because it is O(n^2)
		// int n = this.size();
		// for (int i = 0; i < n; i++) {
		// 	this.remove(0);
		// }

		// for (int i = this.size()-1; i >= 0; i--) {
		// 	this.remove(i);
			//Since we are removing from thd end we don't need to shift everything in the array making it O(1)
		//}
		//In total it becomes O(n)

		//This is O(1)
		//this.internalArray = (E[]) new Object[10];
		//objectCount = 0;
		//Why is this one O(n)
		
		// this.internalArray = (E[]) new Object[objectCount];
		// objectCount = 0;
		objectCount = 0;
		//This makes it seem like there is no objects (but really there is just the user doesn't know)
	}

	/* you can add null and if you print the array it should print null as well, size of [Shriya, null] = 2*/
	//this.remove(i)
	//First time through the loop n-1 things need to be shifted, then n-2 things...
	//(n-1)+(n-2)+(n-3)+...+1+0
	//((n)(n-1))/2 = (n^2 -n)/2 - both n and 2 does not matter so its n^2 meaning its O(n^2)

	public int indexOf(E obj) {
		if (obj == null) {
			for (int i = 0; i < objectCount; i++) {
				if (get(i) == null) {
					return i;
				}
			}
		} else {
			for (int i = 0; i < objectCount; i++) {
				if (get(i).equals(obj)) {
					return i;
				}
			}
		}
		return -1;
	}

	public void removeALL(E obj) {
		MyArrayList<E> replacement = new MyArrayList<E>();
		if (obj == null) {
			for (int i = 0; i < objectCount; i++) {
				if (internalArray[i] != null) {
					replacement.add(internalArray[i]);
				}
			}
		} else {
			for (int i = 0; i < objectCount; i++){
				if (!internalArray[i].equals(obj)) {
					replacement.add(internalArray[i]);
				}
			}
		}
		clear();
		for (int i = 0; i < replacement.size(); i++) {
			add(replacement.get(i));
		}
	}

}