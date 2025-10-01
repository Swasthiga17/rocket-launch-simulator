package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class PreLaunchState implements RocketStateInterface {
    public void handleState(RocketState state) {
        state.setSystemsGo(true);
        state.setStage("Pre-launch");
    }

    public String getStatus() {
        return "All systems are 'Go' for launch.";
    }

    public boolean canTransitionTo(String nextState) {
        return "Stage1".equals(nextState);
    }

    public boolean isMissionComplete() {
        return false;
    }
}