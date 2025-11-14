// Merge Two Sorted List

import java.io.*;
import java.util.*;

class Node {
    int data;
    Node next;
    Node(int d) { data = d; }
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

    public static Node merge(Node a, Node b) {
        if(a == null) return b;
        if(b == null) return a;
        Node head;
        if(a.data < b.data) { head = a; a = a.next; }
        else { head = b; b = b.next; }
        Node tail = head;

        while(a != null && b != null) {
            if(a.data < b.data) {
                tail.next = a; a = a.next;
            } else {
                tail.next = b; b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return head;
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
        String l1 = br.readLine();  // [1,3,5]
        String l2 = br.readLine();  // [2,4,6]
        Node a = createList(l1);
        Node b = createList(l2);
        Node merged = merge(a, b);
        printList(merged);
    }
}
