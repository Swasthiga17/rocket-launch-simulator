package RocketLaunchSimulator.services;

import RocketLaunchSimulator.models.RocketState;
import RocketLaunchSimulator.states.StateManager;
import RocketLaunchSimulator.commands.CommandProcessor;
import java.util.Scanner;

public class RocketService {
    private final RocketState rocketState;
    private final StateManager stateManager;
    private final CommandProcessor commandProcessor;

    public RocketService() {
        this.rocketState = new RocketState();
        this.stateManager = new StateManager(rocketState);
        this.commandProcessor = new CommandProcessor(rocketState, stateManager);
    }

    public void startSimulation() {
        System.out.println("🚀 Rocket Launch Simulator started");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.print(">>> ");
                String input = scanner.nextLine();

                if (input == null || input.trim().isEmpty())
                    continue;

                commandProcessor.processCommand(input);

                if (rocketState.isMissionSuccess() || rocketState.isMissionFailed()) {
                    System.out.println("\n🎯 Mission completed! Type 'exit' to quit or 'help' for other options.");
                }
            } catch (Exception ex) {
                System.out.println("💥 Error: " + ex.getMessage());
            }
        }
    }
}