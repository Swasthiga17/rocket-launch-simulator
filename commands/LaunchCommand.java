package RocketLaunchSimulator.commands;

import RocketLaunchSimulator.interfaces.CommandInterface;
import RocketLaunchSimulator.models.RocketState;
import RocketLaunchSimulator.states.StateManager;

public class LaunchCommand implements CommandInterface {
    private final RocketState state;
    private final StateManager stateManager;

    public LaunchCommand(RocketState state, StateManager stateManager) {
        this.state = state;
        this.stateManager = stateManager;
    }

    public void execute() {
        if (!state.isSystemsGo()) {
            System.out.println("❌ Error: Please run pre-launch checks first using 'start_checks'!");
            return;
        }

        if (state.getTimeElapsed() > 0) {
            System.out.println("❌ Error: Launch already initiated!");
            return;
        }

        System.out.println("🚀 Launch initiated! Ignition sequence started...");
        try {
            Thread.sleep(1000);
            System.out.println("🔥 Main engine ignition!");
            Thread.sleep(500);
            System.out.println("📈 Liftoff!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        stateManager.transitionTo("Stage1");
        stateManager.advanceTime();
        stateManager.displayStatus();
    }

    public String getName() {
        return "launch";
    }
}