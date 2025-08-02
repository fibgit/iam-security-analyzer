package com.cloudsecurity;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = Config.class.getClassLoader()
                .getResourceAsStream("application.properties")){
            props.load(input);
        }catch (IOException e){
            System.err.println("Could not load config: " + e.getMessage() );
        }
    }

    public static String getAwsRegion(){
        return props.getProperty("aws region", "eu-west-2");
    }

    public static String getAwsProfile(){
        return props.getProperty("aws.profile", "default");
    }

}
