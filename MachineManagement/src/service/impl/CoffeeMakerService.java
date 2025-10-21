package service.impl;

import java.util.List;

import entity.Machine;
import enums.MachineType;
import repository.MachineRepository;
import service.MachineService;

public class CoffeeMakerService implements MachineService {

	@Override
	public MachineType getMachineType() {
		return MachineType.COFFEE_MAKER;
	}

	@Override
	public void create(Machine newMachine) {
		MachineRepository.add(newMachine);
	}

	@Override
	public List<Machine> getAll() {
		return MachineRepository.getAll().stream().filter(m -> m.getType() == getMachineType()).toList();
	}

	@Override
	public void update(int id, Machine newMachine) {
		Machine existing = findById(id);
		MachineRepository.update(existing, newMachine);
	}

	@Override
	public void delete(Machine machine) {
		MachineRepository.delete(machine);
	}

	private Machine findById(int id) {
		return MachineRepository.findById(id);
	}
}