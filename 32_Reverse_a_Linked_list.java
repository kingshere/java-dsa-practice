// Reverse a Linked list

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

    public static Node reverseList(Node head) {
        Node prev = null, curr = head, next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void printList(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data);
            if(temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();  // e.g. [1,2,3,4,5]
        Node head = createList(input);
        Node rev = reverseList(head);
        printList(rev);
    }
}
