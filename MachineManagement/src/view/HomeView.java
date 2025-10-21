package view;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import controller.MachineController;
import entity.Machine;
import enums.MachineType;
import factory.MachineDashboardFactory;
import view.dashboard.MachineDashboard;

public class HomeView extends JFrame {

	private static final long serialVersionUID = 1L;

	private MachineController controller;
	private JTable table;
	private DefaultTableModel tableModel;
	private JTabbedPane tabbedPane;
	private MachineDashboardFactory dashboardFactory;

	public HomeView() {
		setTitle("Sistema de Máquinas");
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		controller = new MachineController();
		dashboardFactory = new MachineDashboardFactory();

		tabbedPane = new JTabbedPane();

		JPanel homePanel = new JPanel(new BorderLayout());
		tableModel = new DefaultTableModel(new Object[] { "Tipo", "Nome", "Proprietário", "OS", }, 0);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		homePanel.add(scrollPane, BorderLayout.CENTER);
		refreshHomeTable();
		tabbedPane.addTab("Todas as Máquinas", homePanel);

		for (MachineType type : MachineType.values()) {
			MachineDashboard dashboard = dashboardFactory.createDashboard(type);
			if (dashboard != null && dashboard instanceof JPanel) {
				((JPanel) dashboard).setLayout(new BorderLayout());
				dashboard.showDashboard();
				tabbedPane.addTab(type.getName(), (JPanel) dashboard);
			}
		}

		add(tabbedPane, BorderLayout.CENTER);
	}

	private void refreshHomeTable() {
		tableModel.setRowCount(0);
		List<Machine> machines = controller.list(null);
		for (Machine m : machines) {
			tableModel.addRow(new Object[] { m.getType().getName(), m.getName(), m.getOwnerName(), m.getOperatingSystem() });
		}
	}
}
