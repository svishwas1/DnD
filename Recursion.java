public class Recursion {

	// Prints the value of every node in the singly linked list with the given head,
	// but in reverse
	public static void printListInReverse(ListNode head) {
		ListNode current = head;
		if (current == null) {
			return;
		}
		//System.out.println(head.getNext().getValue());
		
		//System.out.println(head.getValue());
		printListInReverse(head.getNext());
		System.out.println(head.getValue());
	}

	// For the given 2D array of Strings, replaces the String at index[r][c]
	// with "infected" unless the String is "vaccinated";
	// also, any Strings they are orthogonally adjacent to
	// that are not "vaccinated" will also be infected, and any adjacent to
	// them as well etc.
	// Infecting someone who is already infected has no effect
	// Trying to infect outside the confines of the grid also has no effect
	// Precondition: grid has no null entries


	public static void infect(String[][] grid, int r, int c) {
		int numRows = grid.length;
		int numColumns = grid[0].length;

		if (r >= numRows || r < 0) {
			return;
		}
		if (c >= numColumns || c < 0) {
			return;
		}
		if (grid[r][c].equals("vaccinated")) {
			return;
		}
		if (grid[r][c].equals("infected")) {
			return;
		}
		grid[r][c] = "infected";
		infect(grid, r, c+1);
		infect(grid, r, c-1);
		infect(grid, r+1, c);
		infect(grid, r-1, c);
	}

	// How many subsets are there of the numbers 1...n
	// that don't contain any consecutive integers?
	// e.g. for n = 4, the subsets are {}, {1}, {2}, {3}, {4},
	// {1, 3}, {1, 4}, {2, 4}
	// The other subsets of 1,2,3,4 that DO contain consecutive integers are
	// {1,2}, {2,3}, {3,4}, {1,2,3}, {1,2,4}, {1,3,4}, {1,2,3,4}
	// Precondition: n > 0

	//
	public static long countNonConsecutiveSubsets(int n) {
		if (n < 1) {
			return 1;
		} 

		long exclude = countNonConsecutiveSubsets(n-1);
		long include = countNonConsecutiveSubsets(n-2);

		return exclude + include ;
		
	}

	// A kid at the bottom of the stairs can jump up 1, 2, or 3 stairs at a time.
	// How many different ways can they jump up n stairs?
	// Jumping 1-1-2 is considered different than jumping 1-2-1
	// Precondition: n > 0
	public static long countWaysToJumpUpStairs(int n) {
		if (n == 0) {
			return 1;
		}
		if (n < 0) {
			return 0;
		}
	
		long count1 = countWaysToJumpUpStairs(n - 3);
		long count2 = countWaysToJumpUpStairs(n - 2);
		long count3 = countWaysToJumpUpStairs(n - 1);

		return count1 + count2 + count3;
	}

	

	// Everything above this line does NOT require a recursive helper method
	// ----------------------------------
	//Must write a comment to say what the helper method is supposed to do
	// Everything below this line requires a recursive helper method
	// Any recursive helper method you write MUST have a comment describing:
	// 1) what the helper method does/returns
	// 2) your description must include role of each parameter in the helper method

	// Prints all the subsets of str on separate lines
	// You may assume that str has no repeated characters
	// For example, subsets("abc") would print out "", "a", "b", "c", "ab", "ac",
	// "bc", "abc"
	// Order is your choice
	public static void printSubsets(String str) {
		//Can be written with no loops
		printSubsets(str, "");

	}

	//Helper Method
	//possible to printSubsets without any loop
	//Description must mention all the parameters 
	//Print all subsets of word, but with a suffix/prefix attached 
	//This is what you need to call in your recursion
	//Can be only 4 lines long

	//This helper method finds all subsets of the string considering with or without prefix
	//This method does not return anything but it does print out all the subsets 
	public static void printSubsets(String str, String prefix) {
		if (str.length() == 0) {
			System.out.println(prefix);
			return;
		}
		printSubsets(str.substring(1), str.substring(0,1) + prefix);
		printSubsets(str.substring(1), prefix);

	}



	// List contains a single String to start.
	// Prints all the permutations of str on separate lines
	// You may assume that str has no repeated characters
	// For example, permute("abc") could print out "abc", "acb", "bac", "bca",
	// "cab", "cba"
	// Order is your choice
	
	//You want to move the first letter away from the front each time
	//"Morgan" "Mrogan" ... all M starting permutations
	//Then you move O to the front, orgman, ormgan...
	public static void printPermutations(String str) {
		for (int i = 0; i < str.length(); i++) {
			printPermutations(str, str.substring(i, i+1));
		}

	}

	//This helper method finds all permutations of the string starting with the prefix
	//This method does not return anything but it prints out each permutation
	public static void printPermutations(String str, String prefix) {
		if (str.length() == 1) {
			System.out.println(prefix);
		}
		String remove = prefix.substring(prefix.length()-1);
		int index = str.indexOf(remove);
		str = str.substring(0, index) + str.substring(index + 1, str.length());
		for (int i = 0; i < str.length(); i++) {
			printPermutations(str, prefix + str.substring(i, i + 1));
		}


	}

	// Performs a mergeSort on the given array of ints
	// Precondition: you may assume there are NO duplicates!!!

	//Split in half 
	//MergeSprt each of teh two sides
	//Merge the two halves
	//Quick Sort:
	//"Pivot" around a pivot in array 
	//(Moving everything before the pivot to be before add everything after to after)

	//2.) Quick sort beofre the pivot 
	//3/ Quick sort after the pivot 
	
	public static void mergeSort(int[] ints) {
		if (ints.length == 0) {
			return;
		}
		mergeSort(ints, 0, ints.length - 1);



	}
	//This helper method splits the ints array 
	//from the starting index to the middle and from the to the middle to the end index
	//The middle index is found through the startIndex and endIndex
	//It then merges back the two sides of the array into a sorted array
	//This method does not return anything 
	//but it does replace all the values ints ints array with the sorted array values
	//so that the ints array becomes sorted 
	public static void mergeSort(int[] ints, int startIndex, int endIndex) {
		if (startIndex >= endIndex) {
			return;
		}

		int middleIndex = (endIndex + startIndex)/2; 
		mergeSort(ints, startIndex, middleIndex);
		mergeSort(ints, middleIndex + 1, endIndex);

		int[] sorted = new int[(endIndex - startIndex) + 1];

		int counter = 0;
		int j = startIndex;
		int i = middleIndex + 1;

		while(j <= middleIndex && i <= endIndex) {
			if (ints[i] < ints[j]) {
				sorted[counter] = ints[i];
				counter++;
				i++;
			} else {
				sorted[counter] = ints[j];
				counter++;
				j++;
			}
		}
		
		if (j <= middleIndex) {
			for (int start = j; start <= middleIndex; start++) {
				sorted[counter] = ints[start];
				counter++;
			}
		} else if (i <= endIndex) {
			for (int start = i; start <= endIndex; start++) {
				sorted[counter] = ints[start];
				counter++;
			}

		}
		int m = 0;
		for (int k = startIndex; k <= endIndex; k++) {
			ints[k] = sorted[m];
			m++;
		}

	}


	//You have an index at the front and an index at the end on either side of the pivot 
	//if the index on either side of the pivot is on the correct side, you keep moving until you find two problem indexes
	//You then swap the problem indexes 
	//You look for a pair in the wrong place then you swap them 
	//You stop when both your indices meet at the pivot 

	// Performs a quickSort on the given array of ints
	// Use the middle element (index n/2) as the pivot
	// Precondition: you may assume there are NO duplicates!!!
	public static void quickSort(int[] ints) {
		quickSort(ints, 0, ints.length - 1);
	}

	//This helper method first finds the pivot in the middle of the start and end indexes
	//Then it swaps values on the left side that are greater than the pivot 
	//with values from the right side that are less than the pivot 
	//It then calls quick sort on the side of the array that has values less than the pivot
	//And it calls quickSort on the side that has values greater than the pivot
	//This call can be done without making new subarrays by instead using start index and end index
	//in order to indicate what part of the array we are working with
	//This method does not return anything but swaps the values inside the ints array in order to sort them
	public static void quickSort(int[] ints, int startIndex, int endIndex) {
		if (startIndex >= endIndex) {
			return;
		}
		int pivotIndex = (endIndex + startIndex)/2;
		
		int leftPointer = startIndex; 
		int rightPointer = endIndex;
		
		while (leftPointer <= rightPointer) {
			while (ints[leftPointer] < ints[pivotIndex]) {
				leftPointer++;
			}
			while (ints[rightPointer] > ints[pivotIndex]) {
				rightPointer--;
			}
			if (leftPointer <= rightPointer) {
				int leftValue = ints[leftPointer];
				int rightValue = ints[rightPointer];
				int holder = leftValue;
				ints[leftPointer] = rightValue;
				ints[rightPointer] = holder;

				leftPointer++;
				rightPointer--;
			}

		}
		quickSort(ints, startIndex, rightPointer);
		quickSort(ints, leftPointer, endIndex);
	}


	// Prints a sequence of moves (one on each line)
	// to complete a Towers of Hanoi problem:
	// disks start on tower 0 and must end on tower 2.
	// The towers are number 0, 1, 2, and each move should be of
	// the form "1 -> 2", meaning "take the top disk of tower 1 and
	// put it on tower 2" etc.
	public static void solveHanoi(int startingDisks) {
		solveHanoi(0, 1, 2, startingDisks);

	}

	//This helper method solves hanoi for a certain number of disks (numDisks)
	//by using three poles the starting intermediate and target
	//with the goal of moving all the disks to the target using the intermediate pole
	//This method does not return anything but it prints each move made
	public static void solveHanoi(int starting, int intermediate, int target, int numDisks) {
		if (numDisks == 1) {
			System.out.println(starting + "->" + target);
			return;
		}
		solveHanoi(starting, target, intermediate, numDisks - 1);
		System.out.println(starting + "->" + target);
		solveHanoi(intermediate, starting, target, numDisks - 1);

	}

	// You are partaking in a scavenger hunt!
	// You've gotten a secret map to find many of the more difficult
	// items, but they are only available at VERY specific times at
	// specific places. You have an array, times[], that lists at which
	// MINUTE an item is available. Times is sorted in ascending order.
	// Items in the ScavHunt are worth varying numbers of points.
	// You also have an array, points[], same length as times[],
	// that lists how many points each of the corresponding items is worth.
	// Problem is: to get from one location to the other takes 5 minutes,
	// so if there is an item, for example, available at time 23 and another
	// at time 27, it's just not possible for you to make it to both: you'll
	// have to choose!
	// (but you COULD make it from a place at time 23 to another at time 28)
	// Write a method that returns the maximum POINTS you can get.
	// For example, if times = [3, 7, 9]
	// and points = [10, 15, 10]
	// Then the best possible result is getting the item at time 3 and the one at
	// time 9
	// for a total of 20 points, so it would return 20.
	public static int scavHunt(int[] times, int[] points) {
		return scavHunt(times, points, 0);

	}

	//This helper method finds all combinations of paths to take 
	//and returns the points of the path that achieves the highest points
	//It considers the index you are currently at (the time you are at)
	//Then takes two combinations whether you take the item and the points at that current time 
	//or you skip to the next time at which you can decide to take the points or skip again, etc.
	public static int scavHunt(int[] times, int[] points, int index) {
		if (index == -1) {
			return 0;
		}
		if (index >= times.length) {
			return 0;
		}
		int skipPoints = scavHunt(times, points, index + 1);
		
		int newIndex = -1;
		for (int i = index + 1; i < times.length; i++) {
			if (times[i] >= 5 + times[index]) {
				newIndex = i;
				break;
			}
		}
		int goPoints = points[index] + scavHunt(times, points, newIndex);
		
		if (skipPoints >= goPoints) {
			return skipPoints;
		} else {
			return goPoints;
		}
	}
}
