package pack.Practice.shapes;

public class Configuration {
	private String appMode;
	private static Configuration cfg;
	
	// constructor
	public Configuration(String appMode) {
		this.appMode = appMode;
	}
	
	public static Configuration getInstance(String appMode) {
		if(cfg == null) {
			cfg = new Configuration(appMode);
		}
		
		return cfg;
	}
	
	// Setter for appMode
	public void setMode(String appMode) {
		this.appMode = appMode;
	}
	
	// Gteer for appMode
	public String getMode() {
		return appMode;
	}
}
