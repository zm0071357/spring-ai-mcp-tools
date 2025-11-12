package spring.ai.mcp.tools.infrastructure.gateway;

import retrofit2.Call;
import retrofit2.http.*;
import spring.ai.mcp.tools.domain.model.DynResponse;

public interface BilibiliPort {

    /**
     * 发布纯文本动态
     * @param dynamicId 动态ID
     * @param type 动态类型
     * @param rid rid
     * @param content 动态内容
     * @return
     */
    @Multipart
    @POST("/dynamic_svr/v1/dynamic_svr/create")
    Call<DynResponse> sendDyn(@Header("Cookie") String cookie,
                              @Part("dynamic_id") Integer dynamicId,
                              @Part("type") Integer type,
                              @Part("rid") Integer rid,
                              @Part("content") String content);
}
