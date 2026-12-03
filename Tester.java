public class Tester {
    public static void main(String[] args) {
        MyArrayList<String> tester = new MyArrayList<>();
        // int numThings = 10;
        // for (int i = 0; i < numThings; i++) {
        //     tester.add("Thing"+ (i+1));
        // }
        // // String stringy = tester.toString();
        // // System.out.println(stringy.length());
        // System.out.println(tester.size());
        // System.out.println("Done");
        // System.out.println(tester.isEmpty());
        // try {
        //    System.out.println(tester.get(101010)); 
        // } catch (Exception e) {
        //     System.out.println("Index out of bounds");
        // }
        // try {
        //     System.out.println(tester.set(10, "Shriya"));
        // } catch (Exception e) {
        //     System.out.println("Index out of bounds");
        // }
        // System.out.println(tester.get(9));
        // System.out.println(tester.size());
        // System.out.println(tester.contains("Something"));
        // try {
        //     tester.add(11, "Hi");
        // } catch (Exception e) {
        //     System.out.println("Index not valid");
        // }

        // MyArrayList<String> tester1 = new MyArrayList<>();
        // int numThings1 = 5;
        //  for (int i = 0; i < numThings1; i++) {
        //     tester1.add("Number" + (i+1));
        // }
        // tester1.add(2, "Hi");
        // System.out.println(tester1.toString());
        // System.out.println(tester1.remove("Hi"));
        // System.out.println(tester1.toString());
        // System.out.println(tester1.remove(0));
        // System.out.println(tester1.toString());


        // System.out.println(tester1.indexOf("Number3"));
        // tester1.add("Number3");
        // System.out.println(tester1.toString());
        // tester1.removeALL("Number3");
        // System.out.println(tester1.toString());

        // tester1.clear();
        // System.out.println(tester1.size());
        // System.out.println(tester1.toString());


        MyArrayList<String> tester2 = new MyArrayList<>();
        tester2.add("Value1");
        tester2.add("Value2");
        tester2.add(null);
        tester2.add("Value3");
        tester2.add("Value4");
        tester2.add("Value5");
        tester2.add("Value6");
        tester2.add("Value 7");
        tester2.add("Value8");
        tester2.add("Value9");

        System.out.println(tester2.toString());
        System.out.println(tester2.contains(null));
        tester2.add(2, "Shriya");
        System.out.println(tester2.toString());

        try {
            tester2.remove(11);
        } catch (Exception e) {
            System.out.println("Index out of bounds");
        }
        System.out.println(tester2.toString());
        System.out.println(tester2.remove("Shriya"));
        System.out.println(tester2.toString());
        tester.add("Shriya");
        tester.add(null);
        tester.add(null);
        tester.add("Shriya");
        System.out.println();
        System.out.println(tester.toString());
        tester.removeALL(null);
        System.out.println(tester.toString());
        tester.removeALL("Shriya");
        System.out.println(tester.toString());


    }
}
