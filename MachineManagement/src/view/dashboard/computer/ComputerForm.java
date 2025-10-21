package view.dashboard.computer;

import java.awt.GridLayout;

import javax.swing.*;

import controller.MachineController;
import entity.Computer;

public class ComputerForm extends JDialog {

	private static final long serialVersionUID = 1L;

	private JTextField nameField, ownerField, osField, cpuField, ramField;
	private JButton saveButton, cancelButton;
	private Computer computer;
	private ComputerDashboard dashboard;
	private MachineController controller;

	public ComputerForm(Computer computer, ComputerDashboard dashboard) {
		this.computer = computer;
		this.dashboard = dashboard;
		this.controller = new MachineController();

		setTitle(computer == null ? "Adicionar Computador" : "Editar Computador");
		setModal(true);
		setSize(400, 250);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(6, 2));

		add(new JLabel("Nome:"));
		nameField = new JTextField();
		add(nameField);

		add(new JLabel("Proprietário:"));
		ownerField = new JTextField();
		add(ownerField);

		add(new JLabel("Sistema Operacional:"));
		osField = new JTextField();
		add(osField);

		add(new JLabel("CPU:"));
		cpuField = new JTextField();
		add(cpuField);

		add(new JLabel("RAM (GB):"));
		ramField = new JTextField();
		add(ramField);

		saveButton = new JButton("Salvar");
		cancelButton = new JButton("Cancelar");
		add(saveButton);
		add(cancelButton);

		if (computer != null) {
			nameField.setText(computer.getName());
			ownerField.setText(computer.getOwnerName());
			osField.setText(computer.getOperatingSystem());
			cpuField.setText(computer.getCpu());
			ramField.setText(String.valueOf(computer.getRamGb()));
		}

		saveButton.addActionListener(e -> save());
		cancelButton.addActionListener(e -> dispose());
	}

	private void save() {
		String name = nameField.getText();
		String owner = ownerField.getText();
		String os = osField.getText();
		String cpu = cpuField.getText();
		double ram = Double.parseDouble(ramField.getText());

		if (computer == null) {
			Computer newComputer = new Computer(0, name, owner, os, cpu, ram);
			controller.save(newComputer);
		} else {
			computer.setName(name);
			computer.setOwnerName(owner);
			computer.setOperatingSystem(os);
			computer.setCpu(cpu);
			computer.setRamGb(ram);
			controller.update(computer.getId(), computer);
		}
		dashboard.refreshTable();
		dispose();
	}
}
