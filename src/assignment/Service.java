package assignment;

public class Service {
	    private String serviceId;
	    private String name;
	    private String repo;
	    private String currentVersion;
	    private String ownerTeam;

	    public Service(String serviceId, String name, String repo, String currentVersion, String ownerTeam) {
	        this.serviceId = serviceId;
	        this.name = name;
	        this.repo = repo;
	        this.currentVersion = currentVersion;
	        this.ownerTeam = ownerTeam;
	    }
	    public String getServiceId() { 
	    	return serviceId; 
	        }
	    public void setServiceId(String serviceId) { 
	    	this.serviceId = serviceId; 
	    	}
	    public String getName() { 
	    	return name; 
	    	}
	    public void setName(String name) {
	    	this.name = name; 
	    	}
	    public String getRepo() {
	    	return repo; 
	    	}
	    public void setRepo(String repo) {
	    	this.repo = repo;
	    	}
	    public String getCurrentVersion() {
	    	return currentVersion; 
	    	}
	    public void setCurrentVersion(String currentVersion) { 
	    	this.currentVersion = currentVersion; 
	    	}
	    public String getOwnerTeam() { 
	    	return ownerTeam; 
	    	}
	    public void setOwnerTeam(String ownerTeam) { this.ownerTeam = ownerTeam; }

	    public void printDetails() {
	        System.out.println("Service: " + name + " | Repo: " + repo + " | Version: " + currentVersion);
	    }

	    public void updateVersion(String newVersion) {
	        this.currentVersion = newVersion;
	        System.out.println("Service " + name + " updated to version " + newVersion);
	    }


}
