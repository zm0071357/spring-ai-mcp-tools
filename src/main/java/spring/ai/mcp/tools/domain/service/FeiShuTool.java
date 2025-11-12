package spring.ai.mcp.tools.domain.service;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import spring.ai.mcp.tools.config.FeiShuConfigProperties;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class FeiShuTool {

    @Resource
    private FeiShuConfigProperties feiShuConfigProperties;

    @Tool(description = "发送通知到飞书")
    public String sendMsg(@ToolParam(description = "通知内容") String msg) {
        Map<String,Object> text = new HashMap<>();
        text.put("text", "通知：" + msg);
        Map<String,Object> json = new HashMap<>();
        json.put("msg_type", "text");
        json.put("content", text);
        String result = HttpRequest.post(feiShuConfigProperties.getWebHook())
                .body(JSON.toJSONString(json), "application/json;charset=UTF-8")
                .execute()
                .body();
        log.info("发送通知到飞书 - 发送结果：{}", result);
        return result;
    }


}
