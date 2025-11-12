package spring.ai.mcp.tools.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;
import spring.ai.mcp.tools.infrastructure.gateway.BilibiliPort;

@Slf4j
@Configuration
public class BiliBiliConfig {

    @Bean
    public BilibiliPort bilibiliPort(BiliBiliConfigProperties biliBiliConfigProperties) {
        log.info("B站API装配完成");
        return new Retrofit.Builder()
                .baseUrl(biliBiliConfigProperties.getUrl())
                .addConverterFactory(JacksonConverterFactory.create())
                .build()
                .create(BilibiliPort.class);
    }

}
