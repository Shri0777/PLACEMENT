class Main1{ //Parent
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
class Main3 extends Main2{ //Child
    void mobile(){
        System.out.println("Main3 Mobile");
    }
    void speed(){
        System.out.println("Main3 Speed");
    }
}
void main(){
	Main3 m = new Main3();
	m.mobile();
	m.bike();
	m.speed(); 
}
