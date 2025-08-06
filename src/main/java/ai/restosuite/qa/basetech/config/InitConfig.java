package ai.restosuite.qa.basetech.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;

import static ai.restosuite.qa.basetech.util.Constants.LOG_PATH;

@Component
public class InitConfig implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        File f= new File(LOG_PATH);
        if(!f.exists()){
            f.mkdirs();
        }

    }
}
