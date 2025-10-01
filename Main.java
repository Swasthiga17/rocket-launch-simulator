package RocketLaunchSimulator;

import RocketLaunchSimulator.services.RocketService;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Welcome to Rocket Launch Simulator!");
            displayWelcomeBanner();
            
            RocketService rocketService = new RocketService();
            rocketService.startSimulation();
        } catch (Exception ex) {
            System.out.println("💥 Fatal error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    private static void displayWelcomeBanner() {
        System.out.println("    _________________________________________________________");
        System.out.println("   |                                                         |");
        System.out.println("   |                  🚀 ROCKET LAUNCH SIMULATOR            |");
        System.out.println("   |_________________________________________________________|");
        System.out.println("   |                                                         |");
        System.out.println("   |  Simulate a rocket launch from pre-launch to orbit!     |");
        System.out.println("   |  Experience stage separation, orbit achievement,        |");
        System.out.println("   |  and real-time mission updates.                         |");
        System.out.println("   |_________________________________________________________|");
        System.out.println();
        
        System.out.println("🎯 Mission Objective: Launch rocket and achieve stable orbit");
        System.out.println("⚠️  Mission Failure: Rocket runs out of fuel before reaching orbit");
        System.out.println("\nType 'help' to see available commands\n");
    }
}