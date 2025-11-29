package day18;

public class MyLinkedList<E> {
    private class Node<E> {
        Node<E> pre;
        Node<E> next;
        E data;

        public Node(Node<E> pre, Node<E> next, E data) {
            this.pre = pre;
            this.next = next;
            this.data = data;
        }
    }

    private Node<E> head;//头结点
    private Node<E> last;//尾结点
    private int size;//有效元素个数

    public MyLinkedList() {

    }

    public MyLinkedList(Node<E> head, Node<E> last, int size) {
        this.head = head;
        this.last = last;
        this.size = size;
    }
    //任意插入元素
    public void add(int index,E e){
        if(index==0){
            head=new Node<>(null,head,e);
        }
        else{
            //获取前一个指针
          Node<E>pre=  node(index-1);
          Node<E>next= pre.next;
          Node<E>newNode=new Node<>(pre,next,e);
          pre.next=newNode;
        }
        size++;
    }

    //将元素加到链表的尾部
    public boolean add(E e) {
        Node<E>newNode=new Node<>(last,null,e);
        Node<E>l=last;
        last=newNode;
        if(l==null){
            head=newNode;
        }
        else{
            l.next=newNode;
        }
        size++;
        return true;
    }
   public Node<E> node(int index){
        Node<E>start=head;
        for(int i=0;i<index;i++){
            start=start.next;
        }
        return start;
    }
    public E get(int index){
        return  node(index).data;
    }
    public int size(){
        return size;
    }
}
