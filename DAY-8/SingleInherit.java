public class Main1{ //Parent
	void bike(){
		System.out.println("Main Bike");
	}
	void speed(){
		System.out.println("Main Speed");
	}
}
class Main2 extends Main1{ //Child
	void mobile(){
		System.out.println("Main2 Mobile");
	}
	void bike(){
		System.out.println("Main2 bike");
	}
}
void main(){
	Main2 m = new Main2();
	m.mobile();
	m.bike();
	m.speed();
}
