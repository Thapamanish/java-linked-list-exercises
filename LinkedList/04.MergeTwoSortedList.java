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

	public static Node mergeTwoList(Node l1, Node l2){
		if(l1 == null) return l2;
		if(l2 == null) return l1;

		if(l1.data > l2.data){
			Node temp = l1;
			l1 = l2;
			l2 = temp;
		}
		Node res = l1;
		while(l1 != null && l2 != null){
			Node tmp = null;
			while(l1 != null && l1.data <= l2.data ){
				tmp = l1;
				l1 = l1.next;
			}
			tmp.next = l2;

			Node temp = l1;
			l1 = l2;
			l2 = temp;

		}



		return res;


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
		l1.pushEnd(30);
		l1.pushEnd(40);
		l1.pushEnd(60);
		l1.pushEnd(90);
		
		l1.printList();

		Main l2 = new Main();

		l2.pushEnd(20);
		l2.pushEnd(25);
		l2.pushEnd(30);
		l2.pushEnd(50);
		l2.pushEnd(80);
		l2.pushEnd(100);

		l2.printList();

		l1.head = mergeTwoList(l1.head, l2.head);

		l1.printList();



	}
}