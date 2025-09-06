package assignment;
public class DevOpsAppMain {
    public static void main(String[] args) {
        Service service = new Service("S1", "PaymentService", "github.com/payments", "1.0", "TeamA");

        Environment dev = new Environment("Dev", "http://dev.local", 10, "Active");
        Environment prod = new Environment("Prod", "http://prod.local", 100, "Inactive");

        DevOpsManager manager = new DevOpsManager();

        service.printDetails();
        dev.printEnvDetails();
        prod.printEnvDetails();

        prod.activate();
        service.updateVersion("1.1");
        manager.build(service);

        CanaryDeployment canary = new CanaryDeployment("D1", service, dev, "1.1");
        manager.deploy(canary);
        manager.runHealthCheck(canary);
        canary.increaseTraffic(25);
        canary.increaseTraffic(50);
        canary.deploy("1.1", 75);
        canary.increaseTraffic(100);

        BlueGreenDeployment blueGreen = new BlueGreenDeployment("D2", service, prod, "1.2");
        manager.deploy(blueGreen);
        manager.runHealthCheck(blueGreen);
        blueGreen.promote();

        manager.rollback(canary);
        manager.showReleaseHistory();

        System.out.println("Service Owner Team: " + service.getOwnerTeam());
        service.setOwnerTeam("TeamB");
        System.out.println("Updated Owner Team: " + service.getOwnerTeam());
    }
}




