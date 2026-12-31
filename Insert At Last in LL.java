import java.util.Scanner;

class Node{
    int value;
    Node next;
    
    Node(int value){
        this.value = value;
        this.next = null;
    }
}

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of nodes:");
		int n = sc.nextInt();
		
		Node head = null;
		Node tail = null;
		
		System.out.println("Enter the values of node:");
		
		for(int i = 0; i < n; i++){
		    int value = sc.nextInt();
		    
		    Node node = new Node(value);
		    
		    if(head == null){
		        head = node;
		        tail = node;
		    }
		    
		    else{
		        tail.next = node;
		        tail = node;
		    }
		}
		
		// insert in first
		
		System.out.println("Enter the value to inser at last");
		
		
		
		int value = sc.nextInt();
		Node newnode = new Node(value);
		
		tail.next = newnode;
		tail = newnode;
		
		//print
		
		System.out.println("Printed List:");
		
	   Node temp = head;
	   
	   while(temp != null){
	       System.out.print(temp.value + " ->");
	       temp = temp.next;
	   }
	   System.out.println("Null");
	   
		
		
		
	}
}
