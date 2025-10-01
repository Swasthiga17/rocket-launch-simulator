package RocketLaunchSimulator.commands;

import RocketLaunchSimulator.interfaces.CommandInterface;
import RocketLaunchSimulator.models.RocketState;
import RocketLaunchSimulator.states.PreLaunchState;

public class StartChecksCommand implements CommandInterface {
    private final RocketState state;
    private final PreLaunchState preLaunchState;

    public StartChecksCommand(RocketState state) {
        this.state = state;
        this.preLaunchState = new PreLaunchState();
    }

    public void execute() {
        System.out.println("🔍 Running pre-launch checks...");
        
        try {
            Thread.sleep(1000);
            System.out.println("✓ Fuel systems: OK");
            Thread.sleep(500);
            System.out.println("✓ Navigation systems: OK");
            Thread.sleep(500);
            System.out.println("✓ Communication systems: OK");
            Thread.sleep(500);
            System.out.println("✓ Life support: OK");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        preLaunchState.handleState(state);
        System.out.println("🎯 " + preLaunchState.getStatus());
    }

    public String getName() {
        return "start_checks";
    }
}