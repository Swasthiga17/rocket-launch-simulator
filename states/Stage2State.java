package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class Stage2State implements RocketStateInterface {
    public void handleState(RocketState state) {
        state.setStage("Stage2");
        state.setFuel(state.getFuel() - 1.2);
        state.setAltitude(state.getAltitude() + (state.getSpeed() / 3600));
        state.setSpeed(state.getSpeed() + 80);
        state.setTimeElapsed(state.getTimeElapsed() + 1);

        // Check for orbit achievement
        if (state.getAltitude() >= 200 && state.getSpeed() >= 28000) {
            state.setMissionSuccess(true);
            System.out.println("Orbit achieved! Mission Successful.");
        }
    }

    public String getStatus() {
        return "Stage 2: Continuing to orbit...";
    }

    public boolean canTransitionTo(String nextState) {
        return "Orbit".equals(nextState) || "Failure".equals(nextState);
    }

    public boolean isMissionComplete() {
        return false;
    }
}