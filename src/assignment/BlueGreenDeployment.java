package assignment;

public class BlueGreenDeployment extends Deployment {

    public BlueGreenDeployment(String deployId, Service service, Environment environment, String version) {
        super(deployId, service, environment, version);
    }
    public void healthCheck() {
        System.out.println("Blue-Green Strategy: Running health check on new environment...");
    }
    public void promote() {
        System.out.println("Blue-Green Deployment promoted to Production!");
    }
}


