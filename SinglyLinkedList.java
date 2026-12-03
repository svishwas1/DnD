// Implements a singly-linked list.

//get(i) = O(i)
//set(i) = O(i)
//add(i, obj) = O(i)
//remove(i) = O(i)
//remove(obj) = best O(1) worst O(n)
//size() = O(n) (in reality will be O(1) using node count variable)

public class SinglyLinkedList<E> {
	private ListNode<E> head;
	private ListNode<E> tail;

	// Constructor: creates an empty list
	public SinglyLinkedList() {
		head = null;
		tail = null;
		
	}

	// Constructor: creates a list that contains
	// all elements from the array values, in the same order
	public SinglyLinkedList(E[] values) {
		if (values == null || values.length == 0) {
			head = null;
			tail = null;
			return;
		}
		ListNode<E> current = new ListNode<>(values[0]);
		head = current;
		for (int i = 1; i < values.length; i++) {
			ListNode<E> newNode = new ListNode<>(values[i]);
			current.setNext(newNode);
			current = newNode;
		}
		tail = current;
	}
	
	public ListNode<E> getHead() {
		return head;
	}
	
	public ListNode<E> getTail() {
		return tail;
	}

	// Returns true if this list is empty; otherwise returns false.
	public boolean isEmpty() {
		if (head == null) {
			return true;
		}
		return false;
	}

	// Returns the number of elements in this list.
	public int size() {
		int count = 0;
		for (ListNode<E> node = head; node != null; node = node.getNext()) {
			count++;
		}
		return count;
	}

	// Returns true if this list contains an element equal to obj;
	// otherwise returns false.
	public boolean contains(E obj) {
		return (indexOf(obj) != -1);
	}

	// Returns the index of the first element in equal to obj;
	// if not found, returns -1.
	public int indexOf(E obj) {
		int count = 0;
		for (ListNode<E> node = head; node != null; node = node.getNext()) {
			if(node.getValue() == null && obj == null) {
				return count;
			} else if (node.getValue() == null || obj == null) {
				return -1;
			} else if (node.getValue().equals(obj)){
				return count;
			}
			count++;
		}
		return -1;
	}

	// Adds obj to this collection.  Returns true if successful;
	// otherwise returns false.
	
	public boolean add(E obj) {
		ListNode<E> last = new ListNode<>(obj);
		ListNode<E> currentTail = tail;
		if (currentTail == null) {
			head = last;
			tail = last;
		} else {
			currentTail.setNext(last);
			last.setNext(null);
			tail = last;
		}
		return true;

	}

	// Removes the first element that is equal to obj, if any.
	// Returns true if successful; otherwise returns false.
	public boolean remove(E obj) {
		if (head == null) {
			return false;
		}

		if (head.getValue() == null && obj == null) {
			head = head.getNext();
			return true;
		} else if (head.getValue() != null && obj != null) {
			if (head.getValue().equals(obj)) {
				head = head.getNext();
				return true;
			}
		}
		ListNode<E> previousNode = head;
		for (ListNode<E> currentNode = head.getNext(); currentNode != null; currentNode = currentNode.getNext()) {
			if (currentNode.getValue() == null && obj == null) {
				if (currentNode.getNext() == null) {
					previousNode.setNext(null);
					tail = previousNode;
					return true;
				} else {
					previousNode.setNext(currentNode.getNext());
					return true;
				}
			} else if ((currentNode.getValue() != null && obj != null)) {
				if (currentNode.getValue().equals(obj)) {
					if (currentNode.getNext() == null) {
						previousNode.setNext(null);
						tail = previousNode;
						return true;
					} else {
						previousNode.setNext(currentNode.getNext());
						return true;
					}
				}
		
			}
			previousNode = previousNode.getNext();
		}
		return false;

		// if (!contains(obj)) {
		// 	return false;
		// }
		// int index = indexOf(obj);

		// if (index == 0) {
		// 	head = getNode(index + 1);
		// 	return true;
		// } 

		// if (getNode(index).getNext() == null) {
		// 	tail = getNode(index - 1);
		// 	tail.setNext(null);
		// 	return true;
		// }

		// ListNode<E> previous = getNode(index - 1);
		// previous.setNext(getNode(index + 1));
		// return true;
		
	}

	// private int getNode(E obj) {
	// 	int count = 0;
	// 	for (ListNode<E> node = head; node != null; node = node.getNext()) {
	// 		if (node.getValue().equals(obj)) {
	// 			return count;
	// 		} else {
	// 			count++;
	// 		}
	// 	}
	// 	return -1;
	// }
	
	private ListNode<E> getNode(int i) {
		int count = 0;
		for (ListNode<E> node = head; node != null; node = node.getNext()) {
			if (count == i) {
				return node;
			}
			count++;
		}
		throw new IndexOutOfBoundsException();
		
	}

	// Returns the i-th element.               
	public E get(int i) {
		return getNode(i).getValue();
	}

	// Replaces the i-th element with obj and returns the old value.
	public E set(int i, E obj) {
		ListNode<E> currentNode = getNode(i);
		E oldValue = currentNode.getValue();
		currentNode.setValue(obj);
		return oldValue;

	}

	// Inserts obj to become the i-th element. Increments the size
	// of the list by one.
	public void add(int i, E obj) {
		ListNode<E> newNode = new ListNode<>(obj);
		if (i == 0) {
			newNode.setNext(head);
			head = newNode;
			return;
		}
		ListNode<E> previousNode = getNode(i - 1);
		if (previousNode == tail) {
			previousNode.setNext(newNode);
			newNode.setNext(null);
			tail = newNode;
			return;
		}
		newNode.setNext(previousNode.getNext());
		previousNode.setNext(newNode);
	}

	// Removes the i-th element and returns its value.
	// Decrements the size of the list by one.
	public E remove(int i) {
		ListNode<E> node = getNode(i);
		E value = node.getValue();
		
		if (node == head) {
			head = head.getNext();
			return value;
		}

		ListNode<E> previous = getNode(i - 1);
		if (tail == previous.getNext()) {
			previous.setNext(null);
			tail = previous;
			return value;
		}

		previous.setNext(node.getNext());
		return value;
	}

	// Returns a string representation of this list exactly like that for MyArrayList.
	public String toString() {
		//This is just making a list node variable
		//Need NEW to be making a new list node
		StringBuilder s = new StringBuilder("[");
		for (ListNode<E> node = head; node != null; node = node.getNext()) {
			if (node.getNext() == null) {
				s.append(node.getValue());
			} else {
				s.append(node.getValue() + ", ");
			}
		}
		s.append("]");
		return s.toString();
		//Switching is the pointer pointing to the next node but its not the same as the the value in the node
		//Avoid using size in the to string
		//While loop can be used but for loop better


	}
	//Anytime you try to call a method on a null object, if null not accounted for you will get a null pointer exception

}
