public class RecursionTester {
    public static void main(String[] args) {
        //Print List in Reverse Tester
        ListNode first = new ListNode("Head");
        ListNode thing1 = new ListNode("Thing1");
        first.setNext(thing1);
        ListNode thing2 = new ListNode("Thing2");
        thing1.setNext(thing2);
        ListNode thing3 = new ListNode("Thing3");
        thing2.setNext(thing3);
        ListNode thing4 = new ListNode("Thing4");
        thing3.setNext(thing4);
        ListNode thing5 = new ListNode("Thing5");
        thing4.setNext(thing5);
        Recursion.printListInReverse(first);

        ListNode nothing = null;
        Recursion.printListInReverse(nothing);

        ListNode oneNode = new ListNode("One");
        Recursion.printListInReverse(oneNode);

        //Infect Tester 
        System.out.println(" ");
        String[][] infectTester = new String[3][3];
        infectTester[0][0] = "vaccinated";
        infectTester[0][1] = "unvaccinated";
        infectTester[0][2] = "unvaccinated";
        infectTester[1][0] = "unvaccinated";
        infectTester[2][0] = "vaccinated";
        infectTester[1][1] = "unvaccinated";
        infectTester[1][2] = "unvaccinated";
        infectTester[2][1] = "vaccinated";
        infectTester[2][2] = "unvaccinated";
        for (int r = 0; r < infectTester.length; r++) {
            for (int c = 0; c < infectTester[0].length; c++) {
                System.out.print(infectTester[r][c] + " ");
            }
            System.out.println();
        }
        Recursion.infect(infectTester, 1, 1);
        System.out.println();
        for (int r = 0; r < infectTester.length; r++) {
            for (int c = 0; c < infectTester[0].length; c++) {
                System.out.print(infectTester[r][c] + " ");
            }
            System.out.println();
        }

        //countNonConsecutiveSubsets tester 
        System.out.println(Recursion.countNonConsecutiveSubsets(1));
        System.out.println(Recursion.countNonConsecutiveSubsets(5));
        System.out.println(Recursion.countNonConsecutiveSubsets(3));
        System.out.println(Recursion.countNonConsecutiveSubsets(0));

        //countWaysToJumpUpStairs tester
        System.out.println(Recursion.countWaysToJumpUpStairs(3));
        System.out.println(Recursion.countWaysToJumpUpStairs(2));
        System.out.println(Recursion.countWaysToJumpUpStairs(4));
        System.out.println(Recursion.countWaysToJumpUpStairs(1));

        // //mergeSort Tester 
        int[] numbers = {1, 4, 3, 9, 8, 6, 11};
        
        Recursion.mergeSort(numbers);
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        int[] singleNumber = {5};
        Recursion.mergeSort(singleNumber);
        System.out.println(singleNumber[0]);

        System.out.println();
        int[] sortedNumbers = {1, 4, 5, 6};
        Recursion.mergeSort(sortedNumbers);
        for (int i = 0; i < sortedNumbers.length; i++) {
            System.out.print(sortedNumbers[i] + " ");
        }

        System.out.println();
        int[] unsortedNumbers = {6, 5, 4, 1};
        Recursion.mergeSort(unsortedNumbers);
        for (int i = 0; i < unsortedNumbers.length; i++) {
            System.out.print(unsortedNumbers[i] + " ");
        }

        //printSubsets Tester
        Recursion.printSubsets("abc");
        System.out.println();
        Recursion.printSubsets("a");
        System.out.println();
        Recursion.printSubsets("");

        //printPermutatuons Tester
        Recursion.printPermutations("abc");
        Recursion.printPermutations("a");
        Recursion.printPermutations("");

        //solveHanoi Tester
        Recursion.solveHanoi(3);
        Recursion.solveHanoi(1);
        
        //scavHunt Tester
        int[] times = {3, 7, 9};
        int[] points = {10, 15, 10};
        System.out.println(Recursion.scavHunt(times, points));

        int[] times1 = {3};
        int[] points1 = {10};
        System.out.println(Recursion.scavHunt(times1, points1));

        //quickSort Tester 
        int[] values = {1, 3, 7, 2, 9};
        Recursion.quickSort(values);
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }
        System.out.println();
        int[] oneValue = {2};
        Recursion.quickSort(oneValue);
        System.out.println(oneValue[0]);

    }  
}
