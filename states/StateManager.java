package RocketLaunchSimulator.states;

import RocketLaunchSimulator.interfaces.RocketStateInterface;
import RocketLaunchSimulator.models.RocketState;

public class StateManager {
    private final RocketState state;
    private RocketStateInterface currentState;

    public StateManager(RocketState state) {
        this.state = state;
        this.currentState = new PreLaunchState();
    }

    public void transitionTo(String stateName) {
        if (currentState.canTransitionTo(stateName)) {
            switch (stateName) {
                case "Stage1":
                    currentState = new Stage1State();
                    break;
                case "Stage2":
                    currentState = new Stage2State();
                    break;
                case "Orbit":
                    currentState = new OrbitState();
                    break;
                case "Failure":
                    currentState = new FailureState("Insufficient fuel");
                    break;
            }
        }
    }

    public void advanceTime() {
        if (state.isMissionSuccess() || state.isMissionFailed())
            return;

        currentState.handleState(state);

        // Auto-transition logic
        if ("Stage1".equals(state.getStage()) && state.getAltitude() >= 50 && state.getTimeElapsed() >= 60) {
            transitionTo("Stage2");
        } else if ("Stage2".equals(state.getStage()) && state.getAltitude() >= 200 && state.getSpeed() >= 28000) {
            transitionTo("Orbit");
        } else if (state.getFuel() <= 0) {
            transitionTo("Failure");
        }
    }

    public String getCurrentStatus() {
        return currentState.getStatus();
    }

    public boolean isMissionComplete() {
        return currentState.isMissionComplete();
    }

    public void displayStatus() {
        System.out.println("🚀 " + state);
        System.out.println("📊 " + currentState.getStatus());
    }
}