
import java.util.*;
public static void main(String[] args) {
    // Fix encoding for emoji display
    try {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
    } catch (Exception e) {
        // Continue without UTF-8 if not supported
    }
    // ... rest of your main method
}

// ==================================================
// EXERCISE 1: DESIGN PATTERNS DEMONSTRATION
// ==================================================

// 1. BEHAVIORAL PATTERNS (Command, Observer, State)
// 2. CREATIONAL PATTERNS (Singleton, Factory, Builder)
// 3. STRUCTURAL PATTERNS (Adapter, Decorator)

// ==================================================
// BEHAVIORAL PATTERN 1: STATE PATTERN
// ==================================================
interface RocketState {
    void handleState(RocketContext context);
    String getStatus();
    boolean canTransitionTo(String nextState);
}

class PreLaunchState implements RocketState {
    public void handleState(RocketContext context) {
        context.setSystemsGo(true);
        context.setStage("Pre-launch");
    }
    public String getStatus() { return "All systems are 'Go' for launch."; }
    public boolean canTransitionTo(String nextState) { return "Stage1".equals(nextState); }
}

class Stage1State implements RocketState {
    public void handleState(RocketContext context) {
        context.setStage("Stage1");
        context.setFuel(context.getFuel() - 2.0); // Reduced for better success
        context.setAltitude(context.getAltitude() + (context.getSpeed() / 3600));
        context.setSpeed(context.getSpeed() + 200); // Increased for orbit
        context.setTimeElapsed(context.getTimeElapsed() + 1);

        if (context.getAltitude() >= 50 && context.getTimeElapsed() >= 60) {
            context.notifyObservers("Stage 1 complete. Separating stage. Entering Stage 2.");
        }
    }
    public String getStatus() { return "Stage 1: Ascending through atmosphere..."; }
    public boolean canTransitionTo(String nextState) { return "Stage2".equals(nextState) || "Failure".equals(nextState); }
}

class Stage2State implements RocketState {
    public void handleState(RocketContext context) {
        context.setStage("Stage2");
        context.setFuel(context.getFuel() - 0.8); // Reduced for orbit success
        context.setAltitude(context.getAltitude() + (context.getSpeed() / 3600));
        context.setSpeed(context.getSpeed() + 100);
        context.setTimeElapsed(context.getTimeElapsed() + 1);

        if (context.getAltitude() >= 200 && context.getSpeed() >= 28000) {
            context.setMissionSuccess(true);
            context.notifyObservers("Orbit achieved! Mission Successful.");
        }
    }
    public String getStatus() { return "Stage 2: Continuing to orbit..."; }
    public boolean canTransitionTo(String nextState) { return "Orbit".equals(nextState) || "Failure".equals(nextState); }
}

class OrbitState implements RocketState {
    public void handleState(RocketContext context) {
        context.setStage("Orbit");
        context.setMissionSuccess(true);
    }
    public String getStatus() { return "Mission Complete! Satellite successfully placed in orbit."; }
    public boolean canTransitionTo(String nextState) { return false; }
}

class FailureState implements RocketState {
    private final String failureReason;
    public FailureState(String failureReason) { this.failureReason = failureReason; }
    public void handleState(RocketContext context) {
        context.setStage("Failure");
        context.setMissionFailed(true);
    }
    public String getStatus() { return "Mission Failed: " + failureReason; }
    public boolean canTransitionTo(String nextState) { return false; }
}

// ==================================================
// BEHAVIORAL PATTERN 2: OBSERVER PATTERN
// ==================================================
interface Observer {
    void update(String message);
}

class MissionControl implements Observer {
    private String name;
    public MissionControl(String name) { this.name = name; }
    public void update(String message) {
        System.out.println("📡 " + name + " received: " + message);
    }
}

// ==================================================
// BEHAVIORAL PATTERN 3: COMMAND PATTERN
// ==================================================
interface Command {
    void execute();
    String getName();
}

class StartChecksCommand implements Command {
    private RocketContext context;
    public StartChecksCommand(RocketContext context) { this.context = context; }
    public void execute() {
        System.out.println("🔍 Running pre-launch checks...");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println("✓ Fuel systems: OK");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println("✓ Navigation systems: OK");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println("✓ Communication systems: OK");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println("✓ Life support: OK");
        context.transitionTo("PreLaunch");
        System.out.println("🎯 All systems are 'Go' for launch.");
    }
    public String getName() { return "start_checks"; }
}

class LaunchCommand implements Command {
    private RocketContext context;
    public LaunchCommand(RocketContext context) { this.context = context; }
    public void execute() {
        if (!context.isSystemsGo()) {
            System.out.println("❌ Error: Please run pre-launch checks first!");
            return;
        }
        System.out.println("🚀 Launch initiated! Ignition sequence started...");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        System.out.println("🔥 Main engine ignition!");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        System.out.println("📈 Liftoff!");
        context.transitionTo("Stage1");
        context.advanceTime();
        context.displayStatus();
    }
    public String getName() { return "launch"; }
}

class FastForwardCommand implements Command {
    private RocketContext context;
    private int seconds;
    public FastForwardCommand(RocketContext context, int seconds) { 
        this.context = context; 
        this.seconds = seconds;
    }
    public void execute() {
        if ("Pre-launch".equals(context.getStage())) {
            System.out.println("❌ Error: Cannot fast-forward before launch!");
            return;
        }
        System.out.println("⏩ Fast-forwarding " + seconds + " seconds...");
        for (int i = 0; i < seconds; i++) {
            context.advanceTime();
            if (context.isMissionComplete()) break;
            if ((i + 1) % 15 == 0) {
                System.out.println("📊 Progress: " + (i + 1) + "/" + seconds + " seconds");
                context.displayStatus();
            }
        }
        context.displayStatus();
    }
    public String getName() { return "fast_forward " + seconds; }
}

// ==================================================
// CREATIONAL PATTERN 1: SINGLETON PATTERN
// ==================================================
class RocketSimulationManager {
    private static RocketSimulationManager instance;
    private RocketSimulationManager() {}
    
    public static RocketSimulationManager getInstance() {
        if (instance == null) {
            instance = new RocketSimulationManager();
        }
        return instance;
    }
    
    public void startSimulation() {
        System.out.println("🎮 Simulation Manager: Starting rocket simulation...");
    }
}

// ==================================================
// CREATIONAL PATTERN 2: FACTORY PATTERN
// ==================================================
class CommandFactory {
    public static Command createCommand(String type, RocketContext context, String... params) {
        switch (type.toLowerCase()) {
            case "start_checks": return new StartChecksCommand(context);
            case "launch": return new LaunchCommand(context);
            case "fast_forward": 
                if (params.length > 0) {
                    try {
                        int seconds = Integer.parseInt(params[0]);
                        return new FastForwardCommand(context, seconds);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid seconds parameter");
                    }
                }
                throw new IllegalArgumentException("Fast forward requires seconds parameter");
            default: throw new IllegalArgumentException("Unknown command: " + type);
        }
    }
}

// ==================================================
// CREATIONAL PATTERN 3: BUILDER PATTERN
// ==================================================
class RocketConfiguration {
    private final double initialFuel;
    private final double stage1FuelConsumption;
    private final double stage2FuelConsumption;
    
    private RocketConfiguration(Builder builder) {
        this.initialFuel = builder.initialFuel;
        this.stage1FuelConsumption = builder.stage1FuelConsumption;
        this.stage2FuelConsumption = builder.stage2FuelConsumption;
    }
    
    // Getters
    public double getInitialFuel() { return initialFuel; }
    public double getStage1FuelConsumption() { return stage1FuelConsumption; }
    public double getStage2FuelConsumption() { return stage2FuelConsumption; }
    
    // Builder
    public static class Builder {
        private double initialFuel = 100.0;
        private double stage1FuelConsumption = 2.0;
        private double stage2FuelConsumption = 0.8;
        
        public Builder setInitialFuel(double fuel) { 
            this.initialFuel = fuel; 
            return this; 
        }
        public Builder setStage1FuelConsumption(double consumption) { 
            this.stage1FuelConsumption = consumption; 
            return this; 
        }
        public Builder setStage2FuelConsumption(double consumption) { 
            this.stage2FuelConsumption = consumption; 
            return this; 
        }
        public RocketConfiguration build() {
            return new RocketConfiguration(this);
        }
    }
}

// ==================================================
// STRUCTURAL PATTERN 1: ADAPTER PATTERN
// ==================================================
interface LegacyRocketSystem {
    String getOldFormatStatus();
}

class ModernRocketSystem {
    public String getDetailedStatus() {
        return "Modern System: All modules operational";
    }
}

class RocketSystemAdapter implements LegacyRocketSystem {
    private ModernRocketSystem modernSystem;
    public RocketSystemAdapter(ModernRocketSystem modernSystem) {
        this.modernSystem = modernSystem;
    }
    public String getOldFormatStatus() {
        String modernStatus = modernSystem.getDetailedStatus();
        return "Adapted: " + modernStatus.replace("Modern System: ", "");
    }
}

// ==================================================
// STRUCTURAL PATTERN 2: DECORATOR PATTERN
// ==================================================
interface RocketDisplay {
    String display();
}

class BasicRocketDisplay implements RocketDisplay {
    private RocketContext context;
    public BasicRocketDisplay(RocketContext context) { this.context = context; }
    public String display() {
        return String.format("Stage: %s, Fuel: %.1f%%, Altitude: %.1f km", 
            context.getStage(), context.getFuel(), context.getAltitude());
    }
}

class EnhancedRocketDisplay implements RocketDisplay {
    private RocketDisplay basicDisplay;
    public EnhancedRocketDisplay(RocketDisplay basicDisplay) { 
        this.basicDisplay = basicDisplay; 
    }
    public String display() {
        String basic = basicDisplay.display();
        return "🚀 " + basic + " [ENHANCED DISPLAY]";
    }
}

// ==================================================
// CORE ROCKET CONTEXT
// ==================================================
class RocketContext {
    private String stage = "Pre-launch";
    private double fuel = 100.0;
    private double altitude = 0.0;
    private double speed = 0.0;
    private boolean systemsGo = false;
    private int timeElapsed = 0;
    private boolean missionSuccess = false;
    private boolean missionFailed = false;
    private RocketState currentState = new PreLaunchState();
    private List<Observer> observers = new ArrayList<>();
    private RocketConfiguration config;
    
    public RocketContext() {
        // Use Builder pattern for configuration
        this.config = new RocketConfiguration.Builder()
            .setInitialFuel(120.0) // More fuel for success
            .setStage1FuelConsumption(1.8)
            .setStage2FuelConsumption(0.7)
            .build();
        this.fuel = config.getInitialFuel();
        
        // Add observers
        observers.add(new MissionControl("Houston"));
        observers.add(new MissionControl("Cape Canaveral"));
    }
    
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    public void transitionTo(String stateName) {
        if (currentState.canTransitionTo(stateName)) {
            switch (stateName) {
                case "Stage1": currentState = new Stage1State(); break;
                case "Stage2": currentState = new Stage2State(); break;
                case "Orbit": currentState = new OrbitState(); break;
                case "Failure": currentState = new FailureState("Insufficient fuel"); break;
            }
            notifyObservers("Transitioned to: " + stateName);
        }
    }
    
    public void advanceTime() {
        if (missionSuccess || missionFailed) return;
        currentState.handleState(this);
        
        // Auto-transitions
        if ("Stage1".equals(stage) && altitude >= 50 && timeElapsed >= 60) {
            transitionTo("Stage2");
        } else if ("Stage2".equals(stage) && altitude >= 200 && speed >= 28000) {
            transitionTo("Orbit");
        } else if (fuel <= 0 && !missionSuccess) {
            transitionTo("Failure");
        }
    }
    
    public void displayStatus() {
        RocketDisplay basicDisplay = new BasicRocketDisplay(this);
        RocketDisplay enhancedDisplay = new EnhancedRocketDisplay(basicDisplay);
        System.out.println(enhancedDisplay.display());
        System.out.println("📊 " + currentState.getStatus());
        System.out.println("⚡ Speed: " + speed + " km/h | ⏱️ Time: " + timeElapsed + "s");
    }
    
    public boolean isMissionComplete() {
        return missionSuccess || missionFailed;
    }
    
    // Getters and Setters
    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }
    public double getFuel() { return fuel; }
    public void setFuel(double fuel) { this.fuel = Math.max(0, fuel); }
    public double getAltitude() { return altitude; }
    public void setAltitude(double altitude) { this.altitude = altitude; }
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    public boolean isSystemsGo() { return systemsGo; }
    public void setSystemsGo(boolean systemsGo) { this.systemsGo = systemsGo; }
    public int getTimeElapsed() { return timeElapsed; }
    public void setTimeElapsed(int timeElapsed) { this.timeElapsed = timeElapsed; }
    public boolean isMissionSuccess() { return missionSuccess; }
    public void setMissionSuccess(boolean missionSuccess) { this.missionSuccess = missionSuccess; }
    public boolean isMissionFailed() { return missionFailed; }
    public void setMissionFailed(boolean missionFailed) { this.missionFailed = missionFailed; }
}

// ==================================================
// MAIN APPLICATION
// ==================================================
public class RocketSimulator {
    public static void main(String[] args) {
        // Fix encoding for emoji display
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (Exception e) {
            // Continue without UTF-8 if not supported
        }
        
        displayWelcomeBanner();
        demonstrateDesignPatterns();
        new RocketService().startSimulation();
    }
    
    private static void displayWelcomeBanner() {
        System.out.println("    _________________________________________________________");
        System.out.println("   |                  🚀 ROCKET LAUNCH SIMULATOR            |");
        System.out.println("   |_________________________________________________________|");
        System.out.println("   |  Simulate a rocket launch from pre-launch to orbit!     |");
        System.out.println("   |  Experience stage separation, orbit achievement,        |");
        System.out.println("   |  and real-time mission updates.                         |");
        System.out.println("   |_________________________________________________________|");
        System.out.println();
        System.out.println("🎯 Mission: Reach 200km altitude at 28,000 km/h");
        System.out.println("⚠️  Failure: Run out of fuel before orbit");
        System.out.println("\nType 'help' for available commands\n");
    }
    
    private static void demonstrateDesignPatterns() {
        System.out.println("=== DESIGN PATTERNS DEMONSTRATION ===");
        
        // Singleton
        RocketSimulationManager manager = RocketSimulationManager.getInstance();
        manager.startSimulation();
        
        // Adapter
        ModernRocketSystem modernSystem = new ModernRocketSystem();
        LegacyRocketSystem adaptedSystem = new RocketSystemAdapter(modernSystem);
        System.out.println("Adapter: " + adaptedSystem.getOldFormatStatus());
        
        // Builder
        RocketConfiguration config = new RocketConfiguration.Builder()
            .setInitialFuel(150.0)
            .setStage1FuelConsumption(1.5)
            .build();
        System.out.println("Builder: Rocket configured with " + config.getInitialFuel() + "% fuel");
        
        System.out.println("=====================================\n");
    }
}

class RocketService {
    private RocketContext context;
    private Scanner scanner;
    
    public RocketService() {
        this.context = new RocketContext();
        this.scanner = new Scanner(System.in);
    }
    
    public void startSimulation() {
        System.out.println("🚀 Rocket Launch Simulator started");
        
        while (true) {
            try {
                System.out.print(">>> ");
                String input = scanner.nextLine().trim();
                
                if (input.isEmpty()) continue;
                
                String[] parts = input.split(" ");
                String commandName = parts[0].toLowerCase();
                
                switch (commandName) {
                    case "start_checks":
                        Command startChecks = CommandFactory.createCommand("start_checks", context);
                        startChecks.execute();
                        break;
                    case "launch":
                        Command launch = CommandFactory.createCommand("launch", context);
                        launch.execute();
                        break;
                    case "fast_forward":
                        if (parts.length >= 2) {
                            Command fastForward = CommandFactory.createCommand("fast_forward", context, parts[1]);
                            fastForward.execute();
                        } else {
                            System.out.println("❌ Usage: fast_forward [seconds]");
                        }
                        break;
                    case "status":
                        context.displayStatus();
                        break;
                    case "help":
                        showHelp();
                        break;
                    case "exit":
                        System.out.println("👋 Exiting Rocket Launch Simulator. Mission accomplished!");
                        return;
                    default:
                        System.out.println("❌ Unknown command. Type 'help' for available commands.");
                        break;
                }
                
                if (context.isMissionComplete()) {
                    System.out.println("\n🎯 Mission completed! Type 'exit' to quit or try again.");
                }
            } catch (Exception ex) {
                System.out.println("💥 Error: " + ex.getMessage());
            }
        }
    }
    
    private void showHelp() {
        System.out.println("\n📋 AVAILABLE COMMANDS:");
        System.out.println("  start_checks    - Run pre-launch system checks");
        System.out.println("  launch          - Initiate rocket launch");
        System.out.println("  fast_forward X  - Fast-forward simulation by X seconds");
        System.out.println("  status          - Show current rocket status");
        System.out.println("  help            - Show this help message");
        System.out.println("  exit            - Exit the simulator");
        System.out.println("\n🎯 TIP: Try 'fast_forward 80' after launch for orbit success!");
        System.out.println();
    }
}

