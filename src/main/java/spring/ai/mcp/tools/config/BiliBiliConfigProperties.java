package spring.ai.mcp.tools.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "bilibili.config", ignoreInvalidFields = true)
public class BiliBiliConfigProperties {

    /**
     * 请求地址
     */
    private String url;

    /**
     * 账号ID
     */
    private Long loginId;

    /**
     * Cookie
     */
    private String cookie;

    /**
     * csrf
     */
    private String csrf;
}
