package spring.ai.mcp.tools.domain.model;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonClassDescription("发布动态响应体")
@JsonIgnoreProperties(ignoreUnknown = true)
public class DynResponse {

    @JsonProperty("code")
    @JsonPropertyDescription("返回码")
    private Integer code;

    @JsonProperty("message")
    @JsonPropertyDescription("错误信息 - 成功为空")
    private String message;

    @JsonProperty("data")
    @JsonPropertyDescription("数据本体")
    private Data data;

    @lombok.Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonClassDescription("数据本体")
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Data {
        @JsonProperty("结果")
        @JsonPropertyDescription("result")
        private Integer result;

        @JsonProperty("dynamic_id_str")
        @JsonPropertyDescription("动态ID - 字符串形式")
        private String dynamicIdStr;
    }
}
