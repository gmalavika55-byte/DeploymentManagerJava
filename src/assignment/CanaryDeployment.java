package assignment;

public class CanaryDeployment extends Deployment {

    public CanaryDeployment(String deployId, Service service, Environment environment, String version) {
        super(deployId, service, environment, version);
    }

    public void healthCheck() {
        System.out.println("Canary Strategy: Checking health on small traffic before full rollout...");
    }

    public void increaseTraffic(int percent) {
        System.out.println("Canary Deployment shifted to " + percent + "% traffic.");
    }
}

