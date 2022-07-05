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

	public static void deleteNode(Node node){
		// if(node.next == null){
		// 	node = null;          //needed to do if the node is last node. 
		// 	return;
		// }

		node.data = node.next.data;
		node.next = node.next.next;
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

		ll.printList();

		deleteNode(ll.head.next);
		ll.printList();


	}
}