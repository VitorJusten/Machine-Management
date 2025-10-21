package service;

import java.util.List;

import entity.Machine;
import enums.MachineType;

public interface MachineService {

	MachineType getMachineType();
	
	void create(Machine newMachine);
	
	List<Machine> getAll();
	
	void update(int id, Machine newMachine);
	
	void delete(Machine machine);
	
}
