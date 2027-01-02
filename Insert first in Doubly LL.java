import java.util.Scanner;

class Node{
    int value;
    Node next;
    Node prev;
    
    Node(int value){
        this.value = value;
        this.next = null;
        this.prev = null;
    }
}

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of nodes");
		int n = sc.nextInt();
		
		Node head = null;
		Node tail = null;
		
		System.out.println("Enter the values of nodes:");
		
		for(int i = 0; i < n; i++){
		    int value = sc.nextInt();
		    
		    Node node = new Node(value);
		    
		    if(head == null){
		        head = node;
		        tail = node;
		    }
		    else{
		        tail.next = node;
		        node.prev = tail;
		        tail = node;
		    }
		}
		
		//insert at first
		
		System.out.println("Enter the value to insert");
		int value = sc.nextInt();
		
		Node newnode = new Node(value);
		
		if(head == null){
		    head = newnode;
		    tail = newnode;
		}
		else{
		    newnode.next = head;
		    head.prev = newnode;
		    head = newnode;
		}
		
		//print
		
		System.out.println("Doubly LL printing");
		
		Node temp = head;
		
		while(temp != null){
		    System.out.print(temp.value);
		    
		    if(temp.next != null){
		        System.out.print("->");
		        
		    }
		    
		    temp = temp.next;
		}
		

		
	}
}
