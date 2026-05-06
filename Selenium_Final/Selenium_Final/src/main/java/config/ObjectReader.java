package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ObjectReader {

    Properties po;
    FileInputStream fis;
    ObjectReader objReader;
    public ObjectReader() throws IOException {
        po = new Properties();
        fis = new FileInputStream("C:\\Users\\2478571\\Downloads\\Selenium_Final\\Selenium_Final\\Selenium_Final\\ObjectReader\\object.properties");
        po.load(fis);
    }
    public String getUrl(){
        return po.getProperty("baseUrl");
    }

    public String getCity() {
        return po.getProperty("city");
    }

    public String getCheckIn() {
        return po.getProperty("checkIn");
    }

    public String getCheckOut() {
        return po.getProperty("checkOut");
    }

    public String getAttractionCity() {
        return po.getProperty("attractionCity");
    }

    public String getAttractionCheckIn() {
        return po.getProperty("attractionCheckIn");
    }

    public String getAttractionCheckOut() {
        return po.getProperty("attractionCheckOut");
    }
}
