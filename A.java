public class A {
    Node head;
    Node tail;
    class Node {
        int data;
        Node next;
        Node prev;
         Node(int data) {
            this.data=data;
             this.next=null;
              this.prev=null;
        }
    }
        void addFirst(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=newNode;
                tail=newNode;
                return;
            }
        newNode=head;
        head.prev=newNode;
        head=newNode;
    }
void printReverse(){
    if(head==null){
        System.out.println("list isEmpty!");
        return;
    }
    Node ptr=head;
    while (ptr!=null) {
        System.out.println(ptr.data+" ");
        ptr=ptr.next;
        
    }
    }
    public static void main(String[] args) {
        A list=new A();
        list.addFirst(5);
        list.addFirst(6); 
        list.addFirst(4); 
        list.addFirst(8); 
        list.addFirst(2);
        list.print();
        list.addReverse(5);   
    }
}
