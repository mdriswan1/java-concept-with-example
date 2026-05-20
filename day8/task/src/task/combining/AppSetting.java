package task.combining;

public class AppSetting {
	private static AppSetting instance;
	private String theme;
	private String fontSize;
	private String language;
	
	
	
	
	
	
	private AppSetting(Builders build) {
		
		
		this.theme = build.theme;
		this.fontSize = build.fontSize;
		this.language = build.language;
	}


	

	public static class Builders{
		@Override
		public String toString() {
			return "Builders [theme=" + theme + ", fontSize=" + fontSize + ", language=" + language + "]";
		}

		private String theme;
		private String fontSize;
		private String language;
		public Builders() {
			
		}
		
		public Builders theme(String theme) {
			this.theme=theme;
			return this;
		}
		
		public Builders fontSize(String fontSize) {
			this.fontSize=fontSize;
			return this;
		}
		
		public Builders language(String language) {
			this.language=language;
			return this;
		}
		
		public AppSetting build() {
			if(instance==null) {
			return instance= new AppSetting(this);
			}
			System.out.println("already object is created");
			return instance;
		}
		
	}
}
