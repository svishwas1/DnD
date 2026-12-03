import java.awt.Graphics;

/**
 * Implements the list of messages for teletext
 */
public class TeletextList
{
  private ListNode2 heading, topNode;

  /**
   * Creates a circular list of headlines.
   * First creates a circular list with one node, "Today's headlines:".
   * Saves a reference to that node in heading.
   * Adds a node holding an empty string before heading
   * and another node holding an empty string after heading.
   * Appends all the strings from headlines to the list, after
   * the blank line that follows heading,
   * preserving their order.  Sets topNode equal to heading.
   */
  public TeletextList(String[] headlines)
  {
    // YOUR CODE HERE
    heading = new ListNode2("Today's headlines:");                                                  
    topNode = heading;
    ListNode2 emptyNode1 = new ListNode2("");
    ListNode2 emptyNode2 = new ListNode2("");
    
    emptyNode1.setNext(heading);
    emptyNode1.setPrevious(emptyNode2);
    
    emptyNode2.setNext(emptyNode1);
    emptyNode2.setPrevious(heading);

    heading.setNext(emptyNode2);
    heading.setPrevious(emptyNode1);
    
    ListNode2 currentNode = emptyNode2;
    for (int i = 0; i < headlines.length; i++) {
        addAfter(currentNode, headlines[i]);
        currentNode = currentNode.getNext();
    } 
  }

  /**
   * Inserts a node with msg into the headlines list after the blank
   * line that follows heading.
   */
  public void insert(String msg)
  {
    // YOUR CODE HERE
    addAfter(heading.getNext(), msg);
  }

  /**
   * Deletes the node that follows topNode from the headlines list,
   * unless that node happens to be heading or the node before or after
   * heading that holds a blank line.
   */
  public void delete()
  {
    // YOUR CODE HERE
    ListNode2 nextNode = topNode.getNext();
    if (!(nextNode.equals(heading)) && !(nextNode.equals(heading.getNext())) && !(nextNode.equals(heading.getPrevious()))) {
      remove(nextNode);
    }
  }

  /**
   * Scrolls up the headlines list, advancing topNode to the next node.
   */
  public void scrollUp()
  {
    // YOUR CODE HERE
    topNode = topNode.getNext();
  }

  /**
   * Adds a new node with msg to the headlines list before a given node.
   * Returns a reference to the added node.
   */
  private ListNode2 addBefore(ListNode2 node, String msg)
  {
    // YOUR CODE HERE
    return addAfter((node.getPrevious()), msg);
  }

  /**
   * Adds a new node with msg to the headlines list after a given node.
   * Returns a reference to the added node.
   */
  private ListNode2 addAfter(ListNode2 node, String msg)
  {
    // YOUR CODE HERE
    ListNode2 newAdd = new ListNode2(msg);
    newAdd.setNext(node.getNext());
    node.setNext(newAdd);
    newAdd.setPrevious(node);
    newAdd.getNext().setPrevious(newAdd);
    return newAdd;
  }

  /**
   * Removes a given node from the list.
   */
  private void remove(ListNode2 node)
  {
    // YOUR CODE HERE
    node.getPrevious().setNext(node.getNext());
    node.getNext().setPrevious(node.getPrevious());
  }

  /**
   * Draws nLines headlines in g, starting with topNode at x, y
   * and incrementing y by lineHeight after each headline.
   */
  public void draw(Graphics g, int x, int y, int lineHeight, int nLines)
  {
    ListNode2 node = topNode;
    for (int k = 1; k <= nLines; k++)
    {
      g.drawString((String)node.getValue(), x, y);
      y += lineHeight;
      node = node.getNext();
    }
  }
}
