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
		System.out.println("Enter the number of nodes");
		
		int n = sc.nextInt();
		
		Node head = null;
		Node tail = null;
	System.out.println("Enter the Values of nodes");
	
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
	
	//Delete From  Last
	
	if(head == null){
	    System.out.println("LinkedList is Empty");
	}
	else if(head.next == null){
	    head = null;
	}
	
	else{
	    Node temp = head;
	    
	    while(temp.next.next != null){
	        temp = temp.next;
	    }
	    temp.next = null;
	}

	
	//Print 
		Node temp = head;
		
		System.out.println("Printed LinkedList");
		
		while(temp != null){
		    System.out.print(temp.value );
		   
		    
		    if(temp.next != null){
		        System.out.print("->");
		        
		    }
		     temp = temp.next;
		}
		    
		  
		
	}
}
