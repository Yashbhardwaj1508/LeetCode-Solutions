import java.util.Scanner;

class Node{
    int value;
    Node next;
    
    Node(int value){
        this.value = value;
    }
}

public class Main{
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        Node head = null;
        Node tail = null;
        
        System.out.println("Enter the number of Nodes");
        
        int n = sc.nextInt();
        System.out.println("Enter the Values of list");
        
        
        for(int i = 0; i < n; i++){
            
            int value  = sc.nextInt();
            
            Node node = new Node(value);
            
            if(head == null){
                head = new Node(value);
                tail = head;
            }
            else{
                tail.next = new Node(value);
                tail  = tail.next;
            }
            
        }
        Node fast = head;
        Node slow = head;
        
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            
        }
        
      System.out.println(slow.value);
        
        
        
    }
}
