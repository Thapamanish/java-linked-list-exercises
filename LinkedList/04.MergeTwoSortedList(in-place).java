class Node{
	int data;
	Node next;

	Node(int data){
		this.data = data;
		this.next = null;
	}
}


class Main{
	static Node head;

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
		Main l1 = new Main();

		l1.pushEnd(10);
		l1.pushEnd(30);
		l1.pushEnd(40);
		l1.pushEnd(60);
		l1.pushEnd(90);
		
		ll.printList();

		Main l2 = new Main();

		l2.pushEnd(20);
		l2.pushEnd(25);
		l2.pushEnd(30);
		l2.pushEnd(50);
		l2.pushEnd(80);
		l2.pushEnd(100);

		ll.printList();



	}
}