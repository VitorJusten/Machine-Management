package factory;

import java.util.ArrayList;
import java.util.List;

import enums.MachineType;
import service.MachineService;
import service.impl.CoffeeMakerService;
import service.impl.ComputerService;

public class MachineServiceFactory {

    private List<MachineService> services = new ArrayList<>();
    
    public MachineServiceFactory() {
    	services.add(new ComputerService());
    	services.add(new CoffeeMakerService());
    }

    public MachineService createService(MachineType type) {
        for (MachineService service : services) {
            if (service.getMachineType() == type) {
                return service;
            }
        }
        return null;
    }
}