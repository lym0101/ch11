public class VirtualPet {
	
	private int hunger, happiness;
	
	public void main(String[] args) {
		
	}
	public VirtualPet(String n) {
		hunger = 5;
		happiness = 5;
	}
	public VirtualPet (String name, int hunger, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}
	public String getName() {
		return name;
	}
	public int getHunger(){
		return hunger;
	}
	public int getHappiness(){
		return happiness;
	}
	public void feed() {
		if (hunger >= 0) {
			hunger -=3;
		} else hunger = 0;
	}
	public void play(){
		if(happiness <=10 || hunger <= 10) {
			happiness += 2;
			hunger ++;
		} else {
			happiness = 10;
			hunger = 10;
		}
	}
	public boolean isHappy() {
		while(happiness >=7&& hunger <=4){
			return true;
		}
	}
	public String toString(){
		return name + "(hunger " + hunger + " , happiness " + happiness + ")" );
	}
	
}
