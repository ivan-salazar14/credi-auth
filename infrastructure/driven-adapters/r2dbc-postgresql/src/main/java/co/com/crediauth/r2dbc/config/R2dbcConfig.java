package co.com.crediauth.r2dbc.config;

import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class R2dbcConfig {
    
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapperImp();
    }
}
