package RocketLaunchSimulator.interfaces;

import RocketLaunchSimulator.models.RocketState;

public interface RocketStateInterface {
    void handleState(RocketState state);
    String getStatus();
    boolean canTransitionTo(String nextState);
    boolean isMissionComplete();
}