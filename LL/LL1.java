package LL;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class LL1 {
    public static Node ArrToLL(int[] nums){
        Node head=new Node(nums[0]);
        Node ptr=head;
        for(int i=1;i<nums.length;i++){
            Node temp=new Node(nums[i]);
            ptr.next=temp;
            ptr=temp;
        }
        return head;
    }
    public static void traverse(Node head){
        Node temp=head;
        while(temp!=null) {
            System.out.print(temp.data);
            temp = temp.next;
        }
    }
    public static void length(Node head){
        int count=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        int[] arr={2,4,5,6,7};
        Node head=(ArrToLL(arr));
        System.out.println(head.data);
        length(head);
        traverse(head);
    }
}
