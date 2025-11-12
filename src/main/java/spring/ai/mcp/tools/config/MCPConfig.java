package spring.ai.mcp.tools.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import spring.ai.mcp.tools.domain.service.BiliBiliTool;
import spring.ai.mcp.tools.domain.service.FeiShuTool;
import spring.ai.mcp.tools.domain.service.GoodsTool;

@Slf4j
@Configuration
public class MCPConfig {

    @Bean
    public ToolCallbackProvider toolCallbackProvider(GoodsTool goodsTool,
                                                     BiliBiliTool bilibiliTool,
                                                     FeiShuTool feiShuTool) {
        log.info("查询商品MCP服务装配完成");
        log.info("B站MCP服务装配完成");
        log.info("飞书MCP服务装配完成");
        return MethodToolCallbackProvider.builder()
                .toolObjects(goodsTool, bilibiliTool, feiShuTool)
                .build();
    }

}

