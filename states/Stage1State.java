package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class Stage1State implements RocketStateInterface {
    public void handleState(RocketState state) {
        state.setStage("Stage1");
        state.setFuel(state.getFuel() - 2.5);
        state.setAltitude(state.getAltitude() + (state.getSpeed() / 3600));
        state.setSpeed(state.getSpeed() + 150);
        state.setTimeElapsed(state.getTimeElapsed() + 1);

        // Check for stage separation
        if (state.getAltitude() >= 50 && state.getTimeElapsed() >= 60) {
            System.out.println("Stage 1 complete. Separating stage. Entering Stage 2.");
        }
    }

    public String getStatus() {
        return "Stage 1: Ascending through atmosphere...";
    }

    public boolean canTransitionTo(String nextState) {
        return "Stage2".equals(nextState) || "Failure".equals(nextState);
    }

    public boolean isMissionComplete() {
        return false;
    }
}