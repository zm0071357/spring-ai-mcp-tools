package spring.ai.mcp.tools.domain.service;

import jakarta.annotation.Resource;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import spring.ai.mcp.tools.infrastructure.dao.po.Goods;
import spring.ai.mcp.tools.infrastructure.dao.GoodsDao;

import java.util.List;

@Component
public class GoodsTool {

    @Resource
    private GoodsDao goodsDao;

    @Tool(description = "根据商品ID获取商品")
    public Goods getGoodByGoodsId(@ToolParam(description = "商品ID") String goodsId) {
        return goodsDao.getGoodsByID(goodsId);
    }

    @Tool(description = "获取商品列表")
    public List<Goods> getGoodsList() {
        return goodsDao.getGoodsList();
    }

}
