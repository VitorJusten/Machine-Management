package entity;

import enums.MachineType;

public abstract class Machine {
	protected int id;
	protected String name;
	protected String ownerName;
	protected String operatingSystem;
	protected MachineType type;

	public Machine(int id, String name, String ownerName, String operatingSystem, MachineType type) {
		this.id = id;
		this.name = name;
		this.ownerName = ownerName;
		this.operatingSystem = operatingSystem;
		this.type = type;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public String getOperatingSystem() {
		return operatingSystem;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public void setOperatingSystem(String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}

	public MachineType getType() {
		return type;
	}
}
