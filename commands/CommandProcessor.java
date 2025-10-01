package RocketLaunchSimulator.commands;

import RocketLaunchSimulator.interfaces.CommandInterface;
import RocketLaunchSimulator.models.RocketState;
import RocketLaunchSimulator.states.StateManager;
import java.util.HashMap;
import java.util.Map;

public class CommandProcessor {
    private final Map<String, CommandInterface> commands;
    private final RocketState state;
    private final StateManager stateManager;

    public CommandProcessor(RocketState state, StateManager stateManager) {
        this.state = state;
        this.stateManager = stateManager;
        this.commands = new HashMap<>();
        initializeCommands();
    }

    private void initializeCommands() {
        commands.put("start_checks", new StartChecksCommand(state));
        commands.put("launch", new LaunchCommand(state, stateManager));
    }

    public void processCommand(String input) {
        try {
            String[] parts = input.trim().split(" ");
            String commandName = parts[0].toLowerCase();

            switch (commandName) {
                case "start_checks":
                    commands.get("start_checks").execute();
                    break;

                case "launch":
                    commands.get("launch").execute();
                    break;

                case "fast_forward":
                    if (parts.length >= 2) {
                        try {
                            int seconds = Integer.parseInt(parts[1]);
                            if (seconds > 0) {
                                FastForwardCommand fastForwardCommand = new FastForwardCommand(state, stateManager, seconds);
                                fastForwardCommand.execute();
                            } else {
                                System.out.println("❌ Error: Seconds must be positive.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("❌ Error: Invalid number format for seconds.");
                        }
                    } else {
                        System.out.println("❌ Error: Usage: fast_forward [seconds]");
                    }
                    break;

                case "status":
                    stateManager.displayStatus();
                    break;

                case "help":
                    showHelp();
                    break;

                case "exit":
                    System.out.println("👋 Exiting Rocket Launch Simulator. Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Error: Unknown command. Type 'help' for available commands.");
                    break;
            }
        } catch (Exception ex) {
            System.out.println("💥 Error processing command: " + ex.getMessage());
        }
    }

    private void showHelp() {
        System.out.println("\n📋 Available Commands:");
        System.out.println("  start_checks    - Run pre-launch system checks");
        System.out.println("  launch          - Initiate rocket launch");
        System.out.println("  fast_forward X  - Fast-forward simulation by X seconds");
        System.out.println("  status          - Show current rocket status");
        System.out.println("  help            - Show this help message");
        System.out.println("  exit            - Exit the simulator");
        System.out.println();
    }
}