package controller;

import java.util.List;

import entity.Machine;
import enums.MachineType;
import factory.MachineServiceFactory;
import repository.MachineRepository;
import service.MachineService;

public class MachineController {

	private final MachineServiceFactory factory = new MachineServiceFactory();
	
	public Machine findById(MachineType type, int id) {
		return MachineRepository.findById(id);
	}

	public List<Machine> list(MachineType type) {
		if(type == null) {
			return MachineRepository.getAll();
		}
		MachineService service = factory.createService(type);
		return service.getAll();
	}

	public void save(Machine machine) {
		MachineService service = factory.createService(machine.getType());
		service.create(machine);
	}

	public void update(int id, Machine machine) {
		MachineService service = factory.createService(machine.getType());
		service.update(id, machine);
	}

	public void delete(Machine machine) {
		MachineService service = factory.createService(machine.getType());
		service.delete(machine);
	}
	
}
