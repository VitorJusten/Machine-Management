package service.impl;

import java.util.List;

import entity.Machine;
import enums.MachineType;
import repository.MachineRepository;
import service.MachineService;

public class ComputerService implements MachineService {

	@Override
	public MachineType getMachineType() {
		return MachineType.COMPUTER;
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
		Machine machine = findById(id);
		MachineRepository.update(machine, newMachine);
	}

	@Override
	public void delete(Machine machine) {
		MachineRepository.delete(machine);
	}

	private Machine findById(int id) {
		return MachineRepository.findById(id);
	}
}
