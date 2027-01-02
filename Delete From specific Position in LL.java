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
	
	//Delete From  specific
	
	System.out.println("Enter the postion to delete");
	int pos = sc.nextInt();
	
		if(head == null){
	    System.out.println("LinkedList is Empty");
	}
	
	if(pos < 1 || pos > n+1){
	    System.out.println("Invalid postion");
	    
	}
	
	else if(pos == 1){
	    head = head.next;
	}
	
	else{
	    Node temp = head;
	    
	    for(int i = 1 ; i < pos; i++){
	        temp = temp.next;
	        
	    }
	    temp.next = temp.next.next;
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
