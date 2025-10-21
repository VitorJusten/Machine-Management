package factory;

import java.util.ArrayList;
import java.util.List;

import enums.MachineType;
import view.dashboard.MachineDashboard;
import view.dashboard.coffeemaker.CoffeeMakerDashboard;
import view.dashboard.computer.ComputerDashboard;

public class MachineDashboardFactory {

	private List<MachineDashboard> dashboards = new ArrayList<>();

	public MachineDashboardFactory() {
		dashboards.add(new ComputerDashboard());
		dashboards.add(new CoffeeMakerDashboard());
	}

	public MachineDashboard createDashboard(MachineType type) {
		for (MachineDashboard dashboard : dashboards) {
			if (dashboard.getMachineType() == type) {
				return dashboard;
			}
		}
		return null;
	}

}
