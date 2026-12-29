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
		
		System.out.println("Enter the values of nodes:");
		
		
		
		for(int i = 0 ; i < n; i++){
		   
		   int value = sc.nextInt();
		   
		   Node node = new Node(value);
		
		if(head == null){
		    head = node;
		    tail = node;
		}
		else{
		    tail.next =  node;
		    tail =  node;
		}
		   
		   
		   
		}
		
        if (n >= 3) {
            tail.next = head.next.next;
        }
		
		boolean cycle = false;
		
		Node fast = head;
		Node slow = head;
		
		while(fast != null && fast.next != null){
		    fast = fast.next.next;
		    slow = slow.next;
		    
		    
		    if(slow == fast){
		        cycle  = true;
		        break;
		        
		    }
		    
		    
		    
		}
		
		if(cycle){
		    System.out.println("cycle is present");
		}
		    
		    else{
		        System.out.println("cycle not present");
		    }
		
	}
}
