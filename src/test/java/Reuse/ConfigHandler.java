package Reuse;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigHandler {
    Properties properties;
    public   ConfigHandler(String path)  {
        properties =new Properties();
       try{
           FileInputStream fileInputStream =new FileInputStream(path);
           properties.load(fileInputStream);
       }
       catch(IOException e){
           e.printStackTrace();
       }
    }
    public String getValue(String key ){
        return properties.getProperty(key);
    }


}
