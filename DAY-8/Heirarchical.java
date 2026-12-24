class Main1{ //Parent
	void bike(){
		System.out.println("Main Bike");
	}
	void speed(){
		System.out.println("Main Speed");
	}
}
class Main2 extends Main1{ //Child1
	void mobile(){
		System.out.println("Main2 Mobile");
	}
	void bike(){
		System.out.println("Main2 bike");
	}
}
class Main3 extends Main1{ //Child2
    void mobile(){
        System.out.println("Main3 Mobile");
    }
    void speed(){
        System.out.println("Main3 Speed");
    }
}
void main(){
    Main2 m2 = new Main2();
	Main3 m3 = new Main3();
	m2.mobile();
	m2.bike();
	m2.speed(); 
	m3.mobile();
	m3.bike();
	m3.speed();
}
