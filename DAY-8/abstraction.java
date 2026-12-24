abstract class Node{
	abstract void bike(); //declare
	void car(){
		System.out.println("Non abstract method");
	}
}
class Node1 extends Node{
	public void bike(){ //define
		System.out.println("Astract method.");
	}
}
void main(){
	Node1 n = new Node1();
	n.bike();
	n.car();
}
