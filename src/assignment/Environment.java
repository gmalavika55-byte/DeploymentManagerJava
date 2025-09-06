package assignment;

public class Environment {
	    private String envName;   
	    private String url;
	    private int capacity;
	    private String status;    
	    public Environment(String envName, String url, int capacity, String status) {
	        this.envName = envName;
	        this.url = url;
	        this.capacity = capacity;
	        this.status = status;
	    }
	    public String getEnvName() { 
	    	return envName; 
	    	}
	    public void setEnvName(String envName) {
	    	this.envName = envName; 
	    	}
	    public String getUrl() {
	    	return url; 
	    	}
	    public void setUrl(String url) {
	    	this.url = url; 
	    	}
	    public int getCapacity() {
	    	return capacity; 
	    	}
	    public void setCapacity(int capacity) {
	    	this.capacity = capacity; 
	    	}
	    public String getStatus() {
	    	return status; 
	    	}
	    public void setStatus(String status) {
	    	this.status = status; 
	    	}
	    public void printEnvDetails() {
	        System.out.println("Environment: " + envName + " | URL: " + url + " | Status: " + status);
	    }

	    public void activate() {
	        this.status = "Active";
	        System.out.println(envName + " environment is now Active.");
	    }

	    public void deactivate() {
	        this.status = "Inactive";
	        System.out.println(envName + " environment is now Inactive.");
	    }
	

}
