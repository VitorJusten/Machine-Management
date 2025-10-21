package enums;

public enum MachineType {

	COMPUTER("Computador"),
	COFFEE_MAKER("Cafeteira");

	private String name;

	private MachineType(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

}
