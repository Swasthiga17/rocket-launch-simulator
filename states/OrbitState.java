package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class OrbitState implements RocketStateInterface {
    public void handleState(RocketState state) {
        state.setStage("Orbit");
        state.setMissionSuccess(true);
    }

    public String getStatus() {
        return "Mission Complete! Satellite successfully placed in orbit.";
    }

    public boolean canTransitionTo(String nextState) {
        return false; // Mission complete, no further transitions
    }

    public boolean isMissionComplete() {
        return true;
    }
}