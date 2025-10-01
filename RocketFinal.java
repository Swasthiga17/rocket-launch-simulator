import java.util.Scanner;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RocketFinal {
    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("           ROCKET LAUNCH SIMULATOR");
        System.out.println("==================================================");
        System.out.println("Mission: Reach 200km altitude at 28,000 km/h");
        System.out.println("Failure: Run out of fuel before orbit");
        System.out.println("\nType 'help' for commands\n");
        
        // Create results folder
        createResultsFolder();
        
        // Initialize rocket state
        String stage = "Pre-launch";
        double fuel = 100.0;
        double altitude = 0.0;
        double speed = 0.0;
        boolean systemsGo = false;
        int time = 0;
        boolean missionSuccess = false;
        boolean missionFailed = false;
        String missionId = generateMissionId();
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print(">>> ");
            String input = scanner.nextLine().trim();
            
            if (input.equals("start_checks")) {
                System.out.println("Running pre-launch checks...");
                System.out.println("Fuel systems: OK");
                System.out.println("Navigation systems: OK");
                System.out.println("Communication systems: OK");
                System.out.println("Life support: OK");
                systemsGo = true;
                System.out.println("All systems are GO for launch!");
                logMissionEvent(missionId, "Pre-launch checks completed");
            }
            else if (input.equals("launch")) {
                if (!systemsGo) {
                    System.out.println("ERROR: Run 'start_checks' first!");
                    continue;
                }
                System.out.println("LAUNCH INITIATED!");
                System.out.println("Main engine ignition!");
                System.out.println("LIFTOFF!");
                stage = "Stage1";
                logMissionEvent(missionId, "Launch initiated");
                // Advance time once
                time++;
                fuel = Math.max(0, fuel - 2.0);
                altitude += (speed / 3600);
                speed += 200;
                displayStatus(stage, fuel, altitude, speed, time);
            }
            else if (input.startsWith("fast_forward")) {
                if (stage.equals("Pre-launch")) {
                    System.out.println("ERROR: Launch first using 'launch'");
                    continue;
                }
                String[] parts = input.split(" ");
                if (parts.length < 2) {
                    System.out.println("Usage: fast_forward [seconds]");
                    continue;
                }
                int seconds = Integer.parseInt(parts[1]);
                System.out.println("Fast-forwarding " + seconds + " seconds...");
                logMissionEvent(missionId, "Fast-forward initiated: " + seconds + " seconds");
                
                for (int i = 0; i < seconds; i++) {
                    time++;
                    
                    if (stage.equals("Stage1")) {
                        fuel = Math.max(0, fuel - 2.0);
                        altitude += (speed / 3600);
                        speed += 200;
                        
                        if (altitude >= 50 && time >= 60) {
                            System.out.println("Stage 1 complete. Entering Stage 2.");
                            stage = "Stage2";
                            logMissionEvent(missionId, "Stage 1 completed. Stage 2 initiated");
                        }
                    }
                    else if (stage.equals("Stage2")) {
                        fuel = Math.max(0, fuel - 1.0);
                        altitude += (speed / 3600);
                        speed += 100;
                        
                        if (altitude >= 200 && speed >= 28000) {
                            missionSuccess = true;
                            System.out.println("ORBIT ACHIEVED! Mission Successful!");
                            stage = "Orbit";
                            logMissionEvent(missionId, "ORBIT ACHIEVED - Mission Successful!");
                            saveMissionReport(missionId, stage, fuel, altitude, speed, time, true);
                            break;
                        }
                    }
                    
                    if (fuel <= 0 && !missionSuccess) {
                        missionFailed = true;
                        System.out.println("MISSION FAILED: Insufficient fuel");
                        stage = "Failure";
                        logMissionEvent(missionId, "MISSION FAILED - Insufficient fuel");
                        saveMissionReport(missionId, stage, fuel, altitude, speed, time, false);
                        break;
                    }
                    
                    if ((i + 1) % 10 == 0) {
                        System.out.println("Progress: " + (i + 1) + "/" + seconds + " seconds");
                        displayStatus(stage, fuel, altitude, speed, time);
                    }
                }
                displayStatus(stage, fuel, altitude, speed, time);
            }
            else if (input.equals("status")) {
                displayStatus(stage, fuel, altitude, speed, time);
            }
            else if (input.equals("save_report")) {
                saveMissionReport(missionId, stage, fuel, altitude, speed, time, missionSuccess);
                System.out.println("Mission report saved to results folder!");
            }
            else if (input.equals("new_mission")) {
                // Reset for new mission
                stage = "Pre-launch";
                fuel = 100.0;
                altitude = 0.0;
                speed = 0.0;
                systemsGo = false;
                time = 0;
                missionSuccess = false;
                missionFailed = false;
                missionId = generateMissionId();
                System.out.println("New mission created: " + missionId);
            }
            else if (input.equals("help")) {
                System.out.println("\nAVAILABLE COMMANDS:");
                System.out.println("  start_checks    - Run pre-launch checks");
                System.out.println("  launch          - Initiate rocket launch");
                System.out.println("  fast_forward X  - Fast-forward by X seconds");
                System.out.println("  status          - Show current status");
                System.out.println("  save_report     - Save mission report to file");
                System.out.println("  new_mission     - Start a new mission");
                System.out.println("  help            - Show this help");
                System.out.println("  exit            - Exit simulator");
                System.out.println();
            }
            else if (input.equals("exit")) {
                saveMissionReport(missionId, stage, fuel, altitude, speed, time, missionSuccess);
                System.out.println("Mission report saved. Exiting simulator. Mission Complete!");
                break;
            }
            else {
                System.out.println("Unknown command. Type 'help' for commands.");
            }
            
            if (missionSuccess || missionFailed) {
                System.out.println("\nMISSION COMPLETED! Type 'exit' to quit or 'new_mission' to try again.");
            }
        }
        scanner.close();
    }
    
    private static void displayStatus(String stage, double fuel, double altitude, double speed, int time) {
        System.out.printf("Stage: %s, Fuel: %.1f%%, Altitude: %.1f km, Speed: %.0f km/h, Time: %ds%n",
                         stage, fuel, altitude, speed, time);
        
        if (stage.equals("Pre-launch")) {
            System.out.println("Status: Ready for launch");
        } else if (stage.equals("Stage1")) {
            System.out.println("Status: Stage 1 - Ascending");
        } else if (stage.equals("Stage2")) {
            System.out.println("Status: Stage 2 - Orbiting");
        } else if (stage.equals("Orbit")) {
            System.out.println("Status: MISSION SUCCESS - In orbit!");
        } else if (stage.equals("Failure")) {
            System.out.println("Status: MISSION FAILED - No fuel");
        }
    }
    
    private static void createResultsFolder() {
        File folder = new File("results");
        if (!folder.exists()) {
            folder.mkdir();
            System.out.println("Created results folder: " + folder.getAbsolutePath());
        }
    }
    
    private static String generateMissionId() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        return "Mission_" + sdf.format(new Date());
    }
    
    private static void logMissionEvent(String missionId, String event) {
        try {
            FileWriter writer = new FileWriter("results/" + missionId + "_log.txt", true);
            writer.write(new Date() + " - " + event + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Warning: Could not write to log file");
        }
    }
    
    private static void saveMissionReport(String missionId, String stage, double fuel, double altitude, 
                                        double speed, int time, boolean success) {
        try {
            FileWriter writer = new FileWriter("results/" + missionId + "_report.txt");
            writer.write("=== ROCKET MISSION REPORT ===\n");
            writer.write("Mission ID: " + missionId + "\n");
            writer.write("Date: " + new Date() + "\n");
            writer.write("Result: " + (success ? "SUCCESS" : "FAILED") + "\n\n");
            writer.write("FINAL STATUS:\n");
            writer.write("Stage: " + stage + "\n");
            writer.write("Fuel: " + String.format("%.1f", fuel) + "%\n");
            writer.write("Altitude: " + String.format("%.1f", altitude) + " km\n");
            writer.write("Speed: " + String.format("%.0f", speed) + " km/h\n");
            writer.write("Mission Time: " + time + " seconds\n\n");
            
            writer.write("ORBIT REQUIREMENTS:\n");
            writer.write("- Minimum Altitude: 200 km\n");
            writer.write("- Minimum Speed: 28,000 km/h\n");
            writer.write("- Current Status: " + 
                (success ? "ORBIT ACHIEVED!" : "Failed to reach orbit") + "\n");
            
            writer.close();
            System.out.println("Mission report saved: results/" + missionId + "_report.txt");
        } catch (IOException e) {
            System.out.println("Error: Could not save mission report");
        }
    }
}