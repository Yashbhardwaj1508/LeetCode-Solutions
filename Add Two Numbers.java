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
		System.out.println("Enter the number of nodes of list1:");
		
		int n1 = sc.nextInt();
		
		Node head1 = null;
		Node tail1 = null;
		
		System.out.println("Enter the values of node of list1:");
		
		for(int i = 0; i < n1; i++){
		    int value = sc.nextInt();
		    
		    Node node = new Node(value);
		    
		    if(head1 == null){
		        head1 = node;
		        tail1 = node;
		    }
		    else{
		        tail1.next = node;
		        tail1 = node;
		    }
		}
		
			System.out.println("Enter the number of nodes of list2:");
		
		int n2 = sc.nextInt();
		
		Node head2 = null;
		Node tail2 = null;
		
		System.out.println("Enter the values of node of list2:");
		
		for(int i = 0; i < n2; i++){
		    int value = sc.nextInt();
		    
		    Node node = new Node(value);
		    
		    if(head2 == null){
		        head2 = node;
		        tail2 = node;
		    }
		    else{
		        tail2.next = node;
		        tail2 = node;
		    }
		}
		
              Node ans = new Node(-1);
                Node ansTail = ans;
		Node list1 = head1;
		Node list2 = head2;
		int carry = 0;
	
		
		while(list1 != null || list2 != null || carry != 0){
		    
		    int sum = carry;
		    
		    if(list1 != null){
		        sum = sum + list1.value;
		        list1 = list1.next;
		    }
		    
		    
		    if(list2 != null){
		        sum = sum + list2.value;
		        list2 = list2.next;
		    }
		    int digit = sum % 10;
		    carry = sum / 10;
		    
		     Node newNode = new Node(digit);

            ansTail.next = newNode;
            ansTail = newNode;
		    
		}
		
		Node temp = ans.next;
		
		 System.out.println("Result Linked List:");
		while(temp != null){
		    System.out.print(temp.value);
		    
		    
		    if(temp.next != null){
		        System.out.print("->");
		    }
		    
		    temp = temp.next;
		}
		
		System.out.print("-> NULL");
		
		
		
	}
}
