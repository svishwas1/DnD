
public class LinkedListOps {
    //Returns whether or not the singly kinked list which begins at "start"
    //has a loop in it (i.e. one of teh nodes points to an earlier node in the list)
    public static boolean hasLoop(ListNode start) {
    //     int count = 0;
    //     for (ListNode node = start; node != null; node.getNext()) {
    //         ListNode nextNode = node.getNext();
            
    //         int innerCount = 0;
    //         for (ListNode innerNode = start; innerCount < count; innerNode.getNext()) {
    //             if (nextNode == innerNode) {
    //                 return true;
    //             }
    //             innerCount++;
    //         }
    //         count++;
    //     }
    //     return false; 

    // }

    for (ListNode tortoise = start, hare = start; tortoise != null && hare != null; tortoise = tortoise.getNext(), hare = hare.getNext().getNext()) {
                if(tortoise == hare) {
                    return true;
                }
        }
        return false;
    // public static boolean hasLoop(ListNode start) {
    //     ArrayList<ListNode> seenListNodes = new ArrayList<ListNode>();
        
    //     for (ListNode node = start; node != null; node = node.getNext()) {
    //         if (seenListNodes.contains(node)) {
    //             return true;
    //         }
    //         seenListNodes.add(node);
    //     }
    //     return false;
    // }

    // for (int count = 0, ListNode node = start; 
    //         node != null;
    //         count++, node = node.getNext() {
    //     ListNode nextNode = node.getNext();

    //     for (int innerCount = 0; ListNode innerNode = start; 
    //         innerCount< count;
    //         innterCount++; innerNode = innerNode.getNext()) {
    //             if (nextNode == innerNode) {
    //                 return true;
    //             }
    //         }
    //         return false;
    //     )
    //     }
    //)
    //Check every 2n??
    }

    public static void removeValue(ListNode node) {
    //Remove node's value from any LinkedList it might be in
    //Precondition: there is at least one value after 

    //Setting node to be something else will just change the variable not the actual linked list
        node.setValue(node.getNext().getValue());
        node.setNext(node.getNext().getNext());

    }

    public static void printListInReverse(ListNode head) {
        [F1, F2, F3, F4, F5]
        F1 --> F2 --> F3 --> F4 --> F5
        
    }
 }
