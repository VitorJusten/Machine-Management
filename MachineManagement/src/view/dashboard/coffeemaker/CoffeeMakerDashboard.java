package view.dashboard.coffeemaker;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controller.MachineController;
import entity.CoffeeMaker;
import entity.Machine;
import enums.MachineType;
import view.dashboard.MachineDashboard;

public class CoffeeMakerDashboard extends JPanel implements MachineDashboard {

	private static final long serialVersionUID = 1L;
	private MachineController controller;
	private JTable table;
	private DefaultTableModel tableModel;
	private JButton addButton, editButton, deleteButton;
	private List<Integer> rowIds;

	public CoffeeMakerDashboard() {
		controller = new MachineController();
		setLayout(new BorderLayout());
	}

	@Override
	public MachineType getMachineType() {
		return MachineType.COFFEE_MAKER;
	}

	@Override
	public void showDashboard() {
		tableModel = new DefaultTableModel(new Object[] { "Nome", "Proprietário", "OS", "Capacidade Água (L)", "Capacidade Café (L)" }, 0);
		table = new JTable(tableModel);
		refreshTable();

		JScrollPane scrollPane = new JScrollPane(table);
		add(scrollPane, BorderLayout.CENTER);

		JPanel buttonsPanel = new JPanel();
		addButton = new JButton("Adicionar");
		editButton = new JButton("Editar");
		deleteButton = new JButton("Deletar");

		buttonsPanel.add(addButton);
		buttonsPanel.add(editButton);
		buttonsPanel.add(deleteButton);
		add(buttonsPanel, BorderLayout.SOUTH);

		addButton.addActionListener(e -> {
			CoffeeMakerForm form = new CoffeeMakerForm(null, this);
			form.setVisible(true);
		});

		editButton.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row >= 0) {
				int id = rowIds.get(row);
				CoffeeMaker cm = (CoffeeMaker) controller.findById(MachineType.COFFEE_MAKER, id);
				CoffeeMakerForm form = new CoffeeMakerForm(cm, this);
				form.setVisible(true);
			}
		});

		deleteButton.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row >= 0) {
				int id = rowIds.get(row);
				Machine machine = controller.findById(MachineType.COFFEE_MAKER, id);
				controller.delete(machine);
				refreshTable();
			}
		});
	}

	public void refreshTable() {
		tableModel.setRowCount(0);
		rowIds = new ArrayList<>();
		List<Machine> machines = controller.list(MachineType.COFFEE_MAKER);
		for (Machine m : machines) {
			CoffeeMaker c = (CoffeeMaker) m;
			tableModel.addRow(new Object[] { c.getName(), c.getOwnerName(), c.getOperatingSystem(), c.getWaterCapacityLiters(), c.getCoffeeCapacityLiters() });
			rowIds.add(c.getId());
		}
	}
}
