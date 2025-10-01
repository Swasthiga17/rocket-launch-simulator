package RocketLaunchSimulator.models;

public class RocketState {
    private String stage = "Pre-launch";
    private double fuel = 100.0;
    private double altitude = 0.0;
    private double speed = 0.0;
    private boolean systemsGo = false;
    private int timeElapsed = 0;
    private boolean missionSuccess = false;
    private boolean missionFailed = false;
    
    // Getters and setters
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
    
    @Override
    public String toString() {
        return String.format("Stage: %s, Fuel: %.1f%%, Altitude: %.1f km, Speed: %.0f km/h, Time: %ds", 
                           stage, fuel, altitude, speed, timeElapsed);
    }
}