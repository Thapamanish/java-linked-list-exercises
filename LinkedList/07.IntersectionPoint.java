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

	public static Node intersectionPoint(Node headA, Node headB){
		if(headA == null || headB == null) return null;

		Node a = headA;
		Node b = headB;

		while(a != b){
			a = a == null? headB : a.next;
			b = b == null? headA : b.next;
		}

		return a;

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
		Main l1 = new Main();

		l1.pushEnd(10);
		l1.pushEnd(20);
		l1.pushEnd(30);
		l1.pushEnd(40);
		l1.pushEnd(50);

		l1.printList();

		Main l2 = new Main();

		l2.pushEnd(5);
		l2.pushEnd(15);
		l2.head.next.next = l1.head.next.next;

		l2.printList();

		Node res = intersectionPoint(l1.head, l2.head);

		if(res != null) System.out.println(res.data);
		else System.out.println(-1);

	}
}