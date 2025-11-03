import java. util.*;
class My_linked_list{
    Node head;
    void add(int data){
        Node toadd= new Node(data);
        if(isEmpty()){
            head=toadd;
            return;

        }
        Node temp= head;
        while(temp.next!=null){
            temp=temp.next;

        }
        temp.next=toadd;
    }
    void print(){
        Node temp= head;
while(temp !=null){
    System.out.println(temp.data +" ");
            temp=temp.next;

    }
}
boolean isEmpty(){
    return head== null;

}
static class Node{
   int data;
   Node next;
   public Node(int data){
    this.data=data;
    next =null;
   }
}
}
public class Main_linked_list{
    public static void main(String[]args){
        My_linked_list a=new My_linked_list();
        a.add(44);
        a.add(99);
        a.add(33);
        a.print();
        
    }
}