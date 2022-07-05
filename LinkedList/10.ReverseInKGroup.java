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

	public void reverseInGroup(int k){
		if(head == null || k == 1){
			return;
		}
		int cnt = 0;
		Node dummy = new Node(0);
		dummy.next = head;
		Node prev = dummy;
		Node nex;

		Node curr = head;

		while(curr != null){
			cnt += 1;
			curr = curr.next;
		}


		while(cnt > k){
			curr = prev.next;
			nex = curr.next;

			for(int i=1; i<k; i++){
				curr.next = nex.next;
				nex.next = prev.next;
				prev.next = nex;
				nex = curr.next;
			}

			prev = curr;
			cnt -= k;
		}

		head = dummy.next;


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

		ll.reverseInGroup(3);

		ll.printList();
	}
}