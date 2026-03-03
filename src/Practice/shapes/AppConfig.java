package pack.Practice.shapes;

public class AppConfig {
	static AppConfig ac;
	static int count;
	String theme, language;
	private AppConfig(String theme, String language) {
		this.language = language;
		this.theme = theme;
		count++;
	}
	
	public static AppConfig getInstance(String theme,String language) {
		if(ac == null) {
			ac = new AppConfig(theme, language);
		}
		return ac;
	}
	
	public String getTheme() {
		return theme;
	}
	public void setTheme(String theme) {
		this.theme = theme;
	}
	
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getLanguage() {
		return language;
	}
}
