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

	public Node startingPointOfLoop(){
		if(head == null || head.next == null){
			return null;
		}

		Node slow = head;
		Node fast = head;
		Node entry = head;

		while(fast.next != null && fast.next.next != null){
			slow = slow.next;
			fast = fast.next.next;

			if(slow == fast){
				while(slow != entry){
					slow = slow.next;
					entry = entry.next;
				} 

			return entry;
			}

		}

		return null;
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
		ll.head.next.next.next.next = ll.head.next;

		Node startNode = ll.startingPointOfLoop();
		if(startNode != null)
			System.out.println(startNode.data);
		else
			System.out.println(-1);
	}
}