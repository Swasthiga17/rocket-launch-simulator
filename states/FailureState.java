package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class FailureState implements RocketStateInterface {
    private final String failureReason;

    public FailureState(String failureReason) {
        this.failureReason = failureReason;
    }

    public void handleState(RocketState state) {
        state.setStage("Failure");
        state.setMissionFailed(true);
    }

    public String getStatus() {
        return "Mission Failed: " + failureReason;
    }

    public boolean canTransitionTo(String nextState) {
        return false; // Mission failed, no further transitions
    }

    public boolean isMissionComplete() {
        return true;
    }
}