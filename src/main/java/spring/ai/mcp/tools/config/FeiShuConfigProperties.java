package spring.ai.mcp.tools.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "feishu.config", ignoreInvalidFields = true)
public class FeiShuConfigProperties {

    private String appId;

    private String appSecret;

    private String webHook;

}
