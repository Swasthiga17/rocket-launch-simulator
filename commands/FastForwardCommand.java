package RocketLaunchSimulator.commands;

import RocketLaunchSimulator.interfaces.CommandInterface;
import RocketLaunchSimulator.models.RocketState;
import RocketLaunchSimulator.states.StateManager;

public class FastForwardCommand implements CommandInterface {
    private final RocketState state;
    private final StateManager stateManager;
    private final int seconds;

    public FastForwardCommand(RocketState state, StateManager stateManager, int seconds) {
        this.state = state;
        this.stateManager = stateManager;
        this.seconds = seconds;
    }

    public void execute() {
        if ("Pre-launch".equals(state.getStage())) {
            System.out.println("❌ Error: Cannot fast-forward before launch! Use 'launch' first.");
            return;
        }

        if (state.isMissionSuccess() || state.isMissionFailed()) {
            System.out.println("ℹ️  Mission already completed. No further simulation possible.");
            return;
        }

        System.out.println("⏩ Fast-forwarding " + seconds + " seconds...");
        
        for (int i = 0; i < seconds; i++) {
            stateManager.advanceTime();
            
            // Check for mission completion during fast-forward
            if (state.isMissionSuccess() || state.isMissionFailed()) {
                System.out.println("⏹️  Simulation stopped at " + state.getTimeElapsed() + " seconds due to mission completion.");
                break;
            }
            
            // Show progress every 10 seconds
            if ((i + 1) % 10 == 0) {
                System.out.println("📊 Progress: " + (i + 1) + "/" + seconds + " seconds completed");
                stateManager.displayStatus();
            }
        }

        // Final status after fast-forward
        stateManager.displayStatus();
    }

    public String getName() {
        return "fast_forward " + seconds;
    }
}