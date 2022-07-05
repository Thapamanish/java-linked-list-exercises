class Node{
	int data;
	Node next;
	Node(int data){
		this.data = data;
		this.next = next;
	}
}

class Main{
	Node head;

	public Node reverse(Node curr){
		Node prev = null;

		while(curr != null){
			Node next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

		return prev;
	}

	public boolean isPalindrome(){
		if(head == null || head.next == null){
			return true;
		}

		Node slow = head;
		Node fast = head;

		while(fast.next != null && fast.next.next != null){
			slow = slow.next;
			fast = fast.next.next;
		}

		slow.next = reverse(slow.next);

		slow = slow.next;

		Node temp = head;

		while(slow != null){
			if(temp.data != slow.data)
				return false;
			
			temp = temp.next;
			slow = slow.next;
		}
		return true;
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
		ll.pushEnd(30);
		ll.pushEnd(20);
		ll.pushEnd(10);

		ll.printList();

		System.out.println(ll.isPalindrome());
	}
}