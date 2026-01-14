package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigReader {
	
	public static RootConfig config ;
	
	static {
		try {
		ObjectMapper mapper = new ObjectMapper();
		
		InputStream stream = ConfigReader.class
				.getClassLoader().getResourceAsStream("enviornmentConfig.json");
		config = mapper.readValue(stream, RootConfig.class);
		
	}
		catch(Exception e)
		{
			System.out.println("failed to read the json");
			e.printStackTrace();
		}

}
	public static EnvioronmentConfig getActiveEnironment() {
		String runtime = System.getProperty("env");
		
		String selectEnv = (runtime != null) ? runtime :config.getDefaultEnv();
		
		
		
		
		
		System.out.println("selected enviroomenet is : " + selectEnv);
		Map<String, EnvioronmentConfig> envs = config.getEnvioronment();
		return envs.get(selectEnv);
	}
		
	}
