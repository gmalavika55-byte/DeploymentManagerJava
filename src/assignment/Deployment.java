package assignment;
import java.time.LocalDateTime;
public class Deployment {
	    protected String deployId;
	    protected Service service;
	    protected Environment environment;
	    protected String version;
	    protected String state; 
	    protected LocalDateTime timestamp;

	    public Deployment(String deployId, Service service, Environment environment, String version) {
	        this.deployId = deployId;
	        this.service = service;
	        this.environment = environment;
	        this.version = version;
	        this.state = "Initialized";
	        this.timestamp = LocalDateTime.now();
	    }

	    public String getDeployId() {
	    	return deployId; 
	    	}
	    public String getVersion() {
	    	return version; 
	    	}
	    public String getState() {
	    	return state; 
	    	}
	    public Service getService() {
	    	return service; 
	    	}
	    public Environment getEnvironment() {
	    	return environment; 
	    	}

	    public void deploy() {
	        this.state = "Deployed";
	        this.timestamp = LocalDateTime.now();
	        System.out.println("Deployment " + deployId + " deployed version " + version + " to " + environment.getEnvName());
	    }

	    public void deploy(String version, int trafficPercent) {
	        this.version = version;
	        this.state = "Partial Deploy: " + trafficPercent + "% traffic";
	        this.timestamp = LocalDateTime.now();
	        System.out.println("Deployment " + deployId + " deployed version " + version + " to " + trafficPercent + "% of traffic");
	    }

	    public void rollback() {
	        this.state = "RolledBack";
	        System.out.println("Deployment " + deployId + " rolled back!");
	    }

	    public void healthCheck() {
	        System.out.println("Performing default health check... All good!");
	    }

	    public void releaseNotes() {
	        System.out.println("Release Notes: Version " + version + " deployed to " + environment.getEnvName());
	    }
	
}
