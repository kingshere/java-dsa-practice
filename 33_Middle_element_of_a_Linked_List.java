// Middle element of a Linked List

import java.io.*;
import java.util.*;

class Node {
    int data;
    Node next;
    Node(int d) { data = d; next = null; }
}

public class Solution {
    public static Node createList(String input) {
        input = input.replace("[", " ").replace("]", " ");
        StringTokenizer st = new StringTokenizer(input, ", ");
        Node head = null, tail = null;
        while(st.hasMoreTokens()) {
            int val = Integer.parseInt(st.nextToken().trim());
            Node newNode = new Node(val);
            if(head == null) { head = newNode; tail = newNode; }
            else { tail.next = newNode; tail = newNode; }
        }
        return head;
    }

    public static int findMiddle(Node head) {
        Node slow = head, fast = head;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();
        Node head = createList(input);
        System.out.println(findMiddle(head));
    }
}
