package spring.ai.mcp.tools.domain.service;

import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Response;
import spring.ai.mcp.tools.config.BiliBiliConfigProperties;
import spring.ai.mcp.tools.domain.model.DynResponse;
import spring.ai.mcp.tools.infrastructure.gateway.BilibiliPort;

import java.io.IOException;

@Slf4j
@Component
public class BiliBiliTool {

    @Resource
    private BilibiliPort bilibiliPort;

    @Resource
    private BiliBiliConfigProperties biliBiliConfigProperties;

    @Tool(description = "发布动态到B站")
    public DynResponse sendDyn(@ToolParam(description = "动态内容") String content) throws IOException {
        Call<DynResponse> call = bilibiliPort.sendDyn(biliBiliConfigProperties.getCookie(), 0, 4, 0, content);
        Response<DynResponse> response = call.execute();
        log.info("发布动态到B站 - 返回结果:{}", response.body());
        return response.body();
    }

}
