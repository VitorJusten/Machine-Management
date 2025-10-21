package entity;

import enums.MachineType;

public class Computer extends Machine {
	private String cpu;
	private double ramGb;

	public Computer(int id, String name, String ownerName, String operatingSystem, String cpu, double ramGb) {
		super(id, name, ownerName, operatingSystem, MachineType.COMPUTER);
		this.cpu = cpu;
		this.ramGb = ramGb;
	}

	public String getCpu() {
		return cpu;
	}

	public double getRamGb() {
		return ramGb;
	}

	public void setCpu(String cpu) {
		this.cpu = cpu;
	}

	public void setRamGb(double ramGb) {
		this.ramGb = ramGb;
	}

}