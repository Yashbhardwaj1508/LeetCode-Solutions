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
		
		System.out.println("Enter the number of nodes of list :");
		
		int n = sc.nextInt();
		
		System.out.println("Enter the postion to delete from last:");
		
		int x = sc.nextInt();
		
	
		
		Node head = null;
		Node tail = null;
		
		System.out.println("Enter the values of List nodes:");
		
		
		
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
		
		Node temp = head;
		int length = 0;
		
		while(temp != null){
		    length++;
		    temp = temp.next;
		}
		
		if(length == x){
		    head = head.next;
		}
		
		int pos = length - x;
		temp = head;
		
		for(int i = 1; i < pos; i++){
		    
		    temp= temp.next;
		    
		    
		}
		temp.next = temp.next.next;
		
		
		Node result = head;
		
		System.out.println("Deleted list");
		
		while(result != null){
		    System.out.print(result.value + " ");
		    result = result.next;
		}
		

		

		
        
	}
}
