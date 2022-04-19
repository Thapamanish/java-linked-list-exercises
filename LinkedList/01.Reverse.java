class Node{
	int data;
	Node next;

	Node(int data){
		this.data = data;
		this.next = null;
	
	}
}

class Main{
	Node head;

	public void reverse(){
		Node prev = null;
		Node curr = head;
		while(curr != null){
			Node next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		head = prev;

	}

	public void printList(){
	Node curr = head;
	while(curr != null){
		System.out.print(curr.data + " ");
		curr = curr.next;
	}

	System.out.println();

	}
	
	public void pushEnd(int data){
		if(head == null){
			head = new Node(data);
			return;	
		}
		Node curr = head;
		while(curr.next != null){
			curr = curr.next;
		}
		curr.next = new Node(data);
	}



	public static void main(String[] args){

		Main ll = new Main();
		ll.pushEnd(10);
		ll.pushEnd(20);
		ll.pushEnd(30);
		ll.pushEnd(40);
		ll.pushEnd(50);
		ll.pushEnd(60);

		ll.printList();

		ll.reverse();

		ll.printList();

	
	}

}