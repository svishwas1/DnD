import java.util.ArrayList;
//Rescueing pugs faster will take a lot of space 

public class PugSaver {

	//Moves every dog whose breed is "Pug" in the list to the back of the list
	//All non-pugs must remain in the same relative order they were in originally
	//and all pugs must also remain in the same relative order they were in originally

	//Here we are calling methods inside of our for loop whih we need to consider for big O
				//list.get(i).heyNreed().equals(Pug) is all O(1)
				//list.add(list.remove(i)) her list.add is O(1) while list.remove(i) is O(n-i)
				//And the for loop is going n times already so it becomes O(n^2)
				//Definitely need a for loop but everything in the loop needs to be O(1)
				//Rescue pugs is going to have to be O(n)
				//Cannot use O(n) methods inside the for-loops (that go through n things)
				//What you can do is to use badck to back for loops.
	public static void rescuePugs(ArrayList<Dog> list) {
		ArrayList<Dog> holder = new ArrayList<>();
		System.out.println();
		// for (int i = 0; i < list.size(); i++) {
		// 	System.out.print(list.get(i).getBreed() + ", ");
		// }
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i) == null) {
				holder.add(list.get(i));
			} else {
				if ((list.get(i).getBreed()).equals("Pug") == false) {
					holder.add(list.get(i));
				}
			}
		}

		for (int i = 0; i < list.size(); i++) {
			if (list.get(i) == null) {
				continue;
			}
			if ((list.get(i).getBreed()).equals("Pug") == true) {
				holder.add(list.get(i));
			}
		}
		// System.out.println();
		// System.out.println();
		// for (int i = 0; i < holder.size(); i++) {
		// 	System.out.print(holder.get(i).getBreed() + ", ");
		// }
		// System.out.println();
		// System.out.println();
		for (int i = 0; i < list.size(); i++) {
			list.set(i, holder.get(i));
		}

		// for (int i = 0; i < list.size(); i++) {
		// 	System.out.print(list.get(i).getBreed() + ", ");
		// }
		
		//for (int i = 0; i < list.size(); i++) {
			//if (list.get(i).equals("pug"))
			//for (int j = i; j < list.size(); j++) {
				//if (list.get(j).equals("Pug")) {
					//Dog replace = list.get(j);
					//list.set(i, list.get(j));
					//list.set(j, replace);
				//}

			//}
		//}
	}	
}
