package assignment;
import java.util.ArrayList;
import java.util.List;
public class DevOpsManager {	
	    private List<Deployment> deployments = new ArrayList<>();

	    public void build(Service service) {
	        System.out.println("Building service " + service.getName() + " from repo " + service.getRepo());
	    }

	    public void deploy(Deployment deployment) {
	        deployment.deploy();
	        deployments.add(deployment);
	    }

	    public void rollback(Deployment deployment) {
	        deployment.rollback();
	    }

	    public void runHealthCheck(Deployment deployment) {
	        deployment.healthCheck(); 
	    }

	    public void showReleaseHistory() {
	        System.out.println("\n--- Release History ---");
	        for (Deployment d : deployments) {
	            d.releaseNotes();
	        }
	    
	}

}
