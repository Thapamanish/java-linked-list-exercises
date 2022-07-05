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
	public static Node addTwoNumber(Node l1, Node l2){
		Node dummy = new Node(0);
		Node temp = dummy;

		int carry = 0;
		while(l1 != null || l2 != null || carry != 0){
			int sum = 0;

			if(l1 != null){
				sum += l1.data;
				l1 = l1.next;
			}

			if(l2 != null){
				sum += l2.data;
				l2 = l2.next;
			}

			sum += carry;
			carry = sum / 10;
			sum = sum % 10;

			temp.next = new Node(sum);
			temp = temp.next;
		}

		return dummy.next;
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

		l1.pushEnd(1);
		l1.pushEnd(2);
		l1.pushEnd(3);

		l1.printList();

		Main l2 = new Main();

		l2.pushEnd(4);
		l2.pushEnd(9);
		l2.pushEnd(9);
	
		l2.printList();

		l1.head = addTwoNumber(l1.head, l2.head);

		l1.printList();
	}
}