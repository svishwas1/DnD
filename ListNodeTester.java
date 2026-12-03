
public class ListNodeTester {
    public static void main(String[] args){
        // //Don't need to test get head and get tail 
        // System.out.println(tester.toString());
        // System.out.println(tester.getHead().getValue());
        // System.out.println(tester.getTail().getValue());
        // System.out.println(tester.isEmpty());
        // System.out.println(tester.size());
        // System.out.println(tester.indexOf("Shriya"));
        // System.out.println(tester.indexOf("Chetana"));
        // System.out.println(tester.toString());
        // System.out.println(tester.remove("Chetana"));
        // System.out.println(tester.toString());
        // System.out.println(tester.get(2));
        // System.out.println(tester.set(1, "Chetana"));
        // System.out.println(tester.toString());
        // tester.add(1, "Vishwas");
        // System.out.println(tester.toString());
        // System.out.println(tester.remove(2));
        // System.out.println(tester.toString());

        // // System.out.println(tester2.remove("pinapple"));
        // // System.out.println(tester2.toString());
        // // try {
        // //     System.out.println(tester2.remove("guava"));
        // // } catch (Exception e) {
        // //     System.out.println("There is no object");
        // // }

        // System.out.println(tester2.remove("apple"));
        // System.out.println(tester2.toString());
        // System.out.println(tester2.remove("kiwi"));
        // System.out.println(tester2.toString());
        // System.out.println(tester2.remove("orange"));
        // System.out.println(tester2.toString());
        // System.out.println(tester2.remove("flamingo"));
        // System.out.println(tester2.toString());


        SinglyLinkedList<Object> tester3 = new SinglyLinkedList<>();
        System.out.println(tester3.toString());
        System.out.println(tester3.getHead());
        System.out.println(tester3.getTail());

        String[] testerArray = {"apple", "banana", "orange", "pinapple", "kiwi"};
        SinglyLinkedList<Object> tester2 = new SinglyLinkedList<>(testerArray);
        System.out.println(tester2.toString());
        System.out.println(tester2.getHead().getValue());
        System.out.println(tester2.getTail().getValue());

        System.out.println(tester3.isEmpty());
        System.out.println(tester2.isEmpty());

        System.out.println(tester3.size());
        System.out.println(tester2.size());

        System.out.println(tester2.contains("apple"));
        System.out.println(tester2.contains("kiwi"));
        System.out.println(tester2.contains("orange"));
        System.out.println(tester2.contains("flamingo"));

        System.out.println(tester3.indexOf("hello"));
        System.out.println(tester2.indexOf("apple"));
        System.out.println(tester2.indexOf("kiwi"));
        System.out.println(tester2.indexOf("orange"));

        tester3.add("Thing1");
        tester3.add("Thing2");
        System.out.println(tester3.toString());
        System.out.println(tester3.getHead().getValue());
        System.out.println(tester3.getTail().getValue());

        System.out.println(tester3.remove("kiwi"));
        System.out.println(tester3.remove("apple"));
        System.out.println(tester3.remove("orange"));
        System.out.println(tester3.toString());
        System.out.println(tester3.getHead().getValue());
        System.out.println(tester3.getTail().getValue());

        System.out.println(tester2.remove("kiwi"));
        System.out.println(tester2.remove("apple"));
        System.out.println(tester2.remove("orange"));
        System.out.println(tester2.toString());
        System.out.println(tester2.getHead().getValue());
        System.out.println(tester2.getTail().getValue());

        SinglyLinkedList<Object> tester = new SinglyLinkedList<>();
        tester.add("Shriya");
        tester.add("Chetana");
        tester.add("Vishwas");
        tester.add("Orion");

        System.out.println(tester.get(0));
        System.out.println(tester.get(3));
        System.out.println(tester.get(1));
        try {
            System.out.println(tester.get(5));
        } catch (Exception e) {
        }

        tester.set(0, "NewHead");
        tester.set(3, "NewTail");
        tester.set(1, "cool");
        try {
            tester.set(-1, "not good");
        } catch (Exception e) {
            System.out.println("Exception caught");
        }
        System.out.println(tester.toString());

        tester.remove(3);
        tester.remove(0);
        tester.remove(1);
        System.out.println(tester.toString());
        try {
            tester.remove(4);
            
        } catch (Exception e) {
            System.out.println("Exception caught");
        }

        SinglyLinkedList<Object> empty = new SinglyLinkedList<>();
        System.out.println(empty.contains("Hello"));
        System.out.println(empty.indexOf("red"));
        empty.add("One thing");
        System.out.println(empty.toString());
        System.out.println(empty.remove("One thing"));
        System.out.println(empty.remove("Hi"));
        System.out.println(empty.toString());
        try {
            System.out.println(empty.get(0));
        } catch (Exception e) {
           System.out.println("Exception caught");
        }

        try {
            empty.set(0, "bad");
        } catch (Exception e) {
            System.out.println("exception caught");
        }
        empty.add(0, "First thing");
        System.out.println(empty.toString());
        try {
            empty.add(5, "exception");
        } catch (Exception e) {
            System.out.println("exception caught");
        }

        System.out.println(empty.toString());
        empty.remove(0);
        System.out.println(empty.toString());
        try {
            empty.remove(0);
        } catch (Exception e) {
            System.out.println("wrong");
        }


        SinglyLinkedList<Object> oneThing = new SinglyLinkedList<>();
        oneThing.add("number1");
        System.out.println(oneThing.contains("number1"));
        System.out.println(oneThing.indexOf("number1"));
        System.out.println(oneThing.indexOf("red"));

        oneThing.add("number2");
        System.out.println(oneThing.toString());
        System.out.println(oneThing.remove("number1"));
        System.out.println(oneThing.remove("Hi"));
        System.out.println(oneThing.toString());
        System.out.println(oneThing.get(0));
        try {
            System.out.println(oneThing.get(2));
        } catch (Exception e) {
           System.out.println("Exception caught");
        }

        oneThing.set(0, "bad");
        System.out.println(oneThing.toString());
        try {
            oneThing.set(2, "wrong");
        } catch (Exception e) {
            System.out.println("exception caught");
        }
        oneThing.add(1, "Last thing");
        System.out.println(oneThing.toString());
        try {
            oneThing.add(5, "exception");
        } catch (Exception e) {
            System.out.println("Cannot do this");
        }

        System.out.println(oneThing.toString());
        oneThing.remove(0);
        System.out.println(oneThing.toString());
        try {
            oneThing.remove(-1);
        } catch (Exception e) {
            System.out.println("wrong");
        }
        
        
    }
    //Edge cases are super important to look out for 
    //1. Will this work if there is currently nothing in the list 
    //2. Wil it work if there is one thing in the list 
    //3. Will it work if I am messing with the beginning of the list 
    //4. Will it work if I am messing with the end of the list 
    //Need to be throwing INDEX OUT OF BOUNDS EXCEPTIONS 

    //Nodes will stick around even though created in a for loop while variables created in a for loop will go away 
    
}
