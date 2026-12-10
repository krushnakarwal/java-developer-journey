package com.interface_example;

public class Mobile implements ChildClass {
    private int volume = 50; // Lock kela aahe (0 to 100 madhe pahije)

    public void setVolume(int newVolume) {
        if (newVolume >= 0 && newVolume <= 100) { // Niyam!
            this.volume = newVolume;
        } else {
            System.out.println("Volume 0 te 100 madhech pahije!");
        }
    }

    public int getVolume() {
        return volume;
    }

    public static void main(String[] args) {
        Mobile m = new Mobile(); // Mobile cha object banavla

        System.out.println("Suruvaticha volume: " + m.getVolume()); // 50

        m.setVolume(80); // Valid value
        System.out.println("Navin volume: " + m.getVolume()); // 80

        m.setVolume(500); // Invalid value -> niyamamule badalnar nahi
        System.out.println("500 dilayavar volume: " + m.getVolume()); // 80 hi rahil
    }

	@Override
	public void add() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		
	}
}