package view.dashboard.computer;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import javax.swing.table.DefaultTableModel;

import controller.MachineController;
import entity.Computer;
import entity.Machine;
import enums.MachineType;
import view.dashboard.MachineDashboard;

public class ComputerDashboard extends JPanel implements MachineDashboard {

	private static final long serialVersionUID = 1L;

	private MachineController controller;
	private JTable table;
	private DefaultTableModel tableModel;
	private JButton addButton, editButton, deleteButton;
	private List<Integer> rowIds;

	public ComputerDashboard() {
		controller = new MachineController();
		setLayout(new BorderLayout());
	}

	@Override
	public MachineType getMachineType() {
		return MachineType.COMPUTER;
	}

	@Override
	public void showDashboard() {
		tableModel = new DefaultTableModel(new Object[] { "Nome", "Proprietário", "OS", "CPU", "RAM (GB)" }, 0);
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

		// Ações
		addButton.addActionListener(e -> {
			ComputerForm form = new ComputerForm(null, this);
			form.setVisible(true);
		});

		editButton.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row >= 0) {
				int id = rowIds.get(row);
				Computer computer = (Computer) controller.findById(MachineType.COMPUTER, id);
				ComputerForm form = new ComputerForm(computer, this);
				form.setVisible(true);
			}
		});

		deleteButton.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row >= 0) {
				int id = rowIds.get(row);
				Machine machine = controller.findById(MachineType.COMPUTER, id);
				controller.delete(machine);
				refreshTable();
			}
		});
	}

	public void refreshTable() {
		tableModel.setRowCount(0);
		rowIds = new ArrayList<>();
		List<Machine> computers = controller.list(MachineType.COMPUTER);
		for (Machine m : computers) {
			Computer c = (Computer) m;
			tableModel.addRow(new Object[] { c.getName(), c.getOwnerName(), c.getOperatingSystem(), c.getCpu(), c.getRamGb() });
			rowIds.add(c.getId());
		}
	}
}
