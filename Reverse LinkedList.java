import java.util.Scanner;

 class Node{
    int value;
    Node next;
    
    
    
    Node(int value){
        this.value = value;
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
	    
	    System.out.println("Enter the values of List");
	    
	    for(int i=0 ; i < n; i++){
	        int value = sc.nextInt();
	        
	        Node node = new Node(value);
	        
	       if(head == null){
             head = new Node(value);
               tail = head;
                      }
          else{
              tail.next = new Node(value);
              tail = tail.next;
                }
	        }
	    
	    
	   
	    Node prev = null;
	    Node pres = head;
	   
	    
	    while (pres != null){
	        
	         Node next =  pres.next;
	        pres.next = prev;
	        
	        prev = pres;
	        pres = next;
	    } 
	    
	    head = prev;
	    
	  System.out.println("print reverse linkedlist");
	  
	  while(head != null){
	      
	      System.out.print(head.value + " ");
	      head = head.next;
	  }
		
	}
}
