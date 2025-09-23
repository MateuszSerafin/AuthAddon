package pl.techblock.auth;

import org.yaml.snakeyaml.Yaml;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;

public class Config {

    public static boolean debugPackets = false;
    public static List<String> whiteListedPackets;

    public static void readConfig() {
        try {
            File configFile = new File(new File(".") + "/config/AuthAddon.yaml");

            if (!configFile.exists()) {
                InputStream resourceAsStream = Config.class.getClassLoader().getResourceAsStream("AuthAddon.yaml");
                Files.copy(resourceAsStream, configFile.toPath());
                resourceAsStream.close();
            }

            Yaml yaml = new Yaml();

            InputStream configStream = new FileInputStream(configFile);

            HashMap<Object, Object> rawFileLoad  = yaml.load(configStream);

            configStream.close();

            whiteListedPackets = (List<String>) rawFileLoad.get("whiteListedPackets");
        } catch (Exception e) {
            //shouldn't happen
            throw new RuntimeException(e);
        }
    }
}