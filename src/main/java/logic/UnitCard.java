package logic;

public class UnitCard {

    private String name;
	private int bloodCost;
	private int power;
	private int health;
	private String flavorText;

    public UnitCard(String name, int bloodCost, int power, int health, String flavorText){
        setName(name);
        setBloodCost(bloodCost);
        setPower(power);
        setHealth(health);
        setFlavorText(flavorText);
    }

	public String toString() {
		return this.getName() + " (POW: " + this.getPower() + ", HP: " + this.getHealth() + ")";
	}

    public void setName(String name) {
        if(name.isBlank()){
            this.name = "Creature";
        } else {
            this.name = name;
        }
    }

    public void setBloodCost(int bloodCost) {
        if(bloodCost < 0) {
            this.bloodCost = 0;
        } else {
            this.bloodCost = bloodCost;
        }
    }

    public void setPower(int power) {
        this.power = power;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setFlavorText(String flavorText) {
        this.flavorText = flavorText;
    }


}
