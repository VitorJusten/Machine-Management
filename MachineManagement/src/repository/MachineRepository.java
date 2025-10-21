package repository;

import java.util.ArrayList;
import java.util.List;

import entity.CoffeeMaker;
import entity.Computer;
import entity.Machine;

public class MachineRepository {
	private static final List<Machine> machines = new ArrayList<>();
	private static int nextId = 1;

	static {
		machines.add(new Computer(nextId++, "PC-Alpha", "Alice", "Windows 10", "Intel i5", 8192));
		machines.add(new Computer(nextId++, "PC-Beta", "Bob", "Ubuntu 20.04", "Ryzen 5", 16384));
		machines.add(new Computer(nextId++, "PC-Gamma", "Carol", "Windows 11", "Intel i7", 32768));
		
		machines.add(new CoffeeMaker(nextId++, "CoffeeMaster 1000", "Dave", "EmbeddedOS v1.2", 2.0, 0.5));
        machines.add(new CoffeeMaker(nextId++, "BaristaPro", "Eve", "CoffeeOS 2.3", 1.5, 0.3));
        machines.add(new CoffeeMaker(nextId++, "EspressoX", "Frank", "JavaBrew 3.0", 3.0, 0.8));
	}
	
	public static List<Machine> getAll() {
		return machines;
	}
	
	public static Machine findById(int id) {
		return machines.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
	}
	
	public static void delete(Machine machine) {
		machines.remove(machine);
	}
	public static void add(Machine newMachine) {
		newMachine.setId(nextId++);
		machines.add(newMachine);
	}
	
	public static void update(Machine actual, Machine newMachine) {
	    int index = machines.indexOf(actual);
	    if (index != -1) {
	        newMachine.setId(actual.getId());
	        machines.set(index, newMachine);
	    }
	}
	
}
