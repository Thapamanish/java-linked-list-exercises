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

	public static void printList(){
		Node curr = head;
		while(curr != null){
			System.out.print(curr.data + " ");
			curr = curr.next;
		}

		System.out.println();
	}

	public static void pushEnd(int data){
		if(head == null ){
			head = new Node(data);
			return;
		}
		Node curr = head;
		while(curr.next != null){
			curr = curr.next;
		}
		curr.next = new Node(data);
	}

	public static void removeNthNode(int n){
		Node start = new Node(0);
		start.next = head;
		Node fast = start;
		Node slow = start;

		for(int i = 1; i <= n; i++){
			fast = fast.next;
		}

		while(fast.next != null){
			fast = fast.next;
			slow = slow.next;
		}

		slow.next = slow.next.next;

		head = start.next;
	}


	public static void main(String[] args){
		Main ll = new Main();
		ll.pushEnd(10);
		ll.pushEnd(20);
		ll.pushEnd(30);
		ll.pushEnd(40);
		ll.pushEnd(50);

		ll.printList();

		ll.removeNthNode(5); //edge case of removing first node

		ll.printList();

		ll.removeNthNode(2);

		ll.printList();
	}
}