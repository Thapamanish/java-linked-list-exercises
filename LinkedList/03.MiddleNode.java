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

	public void middleNode(){
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null){
			fast = fast.next.next;
			slow = slow.next;
		}

		System.out.print(slow.data);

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

		ll.middleNode();
	}
}