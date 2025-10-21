package view.dashboard.coffeemaker;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.MachineController;
import entity.CoffeeMaker;

public class CoffeeMakerForm extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField nameField, ownerField, osField, waterField, coffeeField;
	private JButton saveButton, cancelButton;
	private CoffeeMaker coffeeMaker;
	private CoffeeMakerDashboard dashboard;
	private MachineController controller;

	public CoffeeMakerForm(CoffeeMaker coffeeMaker, CoffeeMakerDashboard dashboard) {
		this.coffeeMaker = coffeeMaker;
		this.dashboard = dashboard;
		this.controller = new MachineController();

		setTitle(coffeeMaker == null ? "Adicionar Cafeteira" : "Editar Cafeteira");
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

		add(new JLabel("Capacidade Água (L):"));
		waterField = new JTextField();
		add(waterField);

		add(new JLabel("Capacidade Café (L):"));
		coffeeField = new JTextField();
		add(coffeeField);

		saveButton = new JButton("Salvar");
		cancelButton = new JButton("Cancelar");
		add(saveButton);
		add(cancelButton);

		if (coffeeMaker != null) {
			nameField.setText(coffeeMaker.getName());
			ownerField.setText(coffeeMaker.getOwnerName());
			osField.setText(coffeeMaker.getOperatingSystem());
			waterField.setText(String.valueOf(coffeeMaker.getWaterCapacityLiters()));
			coffeeField.setText(String.valueOf(coffeeMaker.getCoffeeCapacityLiters()));
		}

		saveButton.addActionListener(e -> save());
		cancelButton.addActionListener(e -> dispose());
	}

	private void save() {
		String name = nameField.getText();
		String owner = ownerField.getText();
		String os = osField.getText();
		double water = Double.parseDouble(waterField.getText());
		double coffee = Double.parseDouble(coffeeField.getText());

		if (coffeeMaker == null) {
			CoffeeMaker newCoffee = new CoffeeMaker(0, name, owner, os, water, coffee);
			controller.save(newCoffee);
		} else {
			coffeeMaker.setName(name);
			coffeeMaker.setOwnerName(owner);
			coffeeMaker.setOperatingSystem(os);
			coffeeMaker.setWaterCapacityLiters(water);
			coffeeMaker.setCoffeeCapacityLiters(coffee);
			controller.update(coffeeMaker.getId(), coffeeMaker);
		}

		dashboard.refreshTable();
		dispose();
	}
}
