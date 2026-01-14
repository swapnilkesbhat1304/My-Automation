package config;

import java.util.Map;

public class RootConfig {
	
	private String defaultEnv ;
	private Map<String, EnvioronmentConfig> environmant;
	
	public String getDefaultEnv() {
		return defaultEnv;
	}
	
	public Map<String, EnvioronmentConfig> getEnvioronment(){
		return environmant;
	}
	public EnvioronmentConfig getActiveEnvironment() {
		return environmant.get(defaultEnv);
	}

}
