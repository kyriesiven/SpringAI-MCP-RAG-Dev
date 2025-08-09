package com.siven.mcp.tool;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.siven.Bean.CreateProductRequest;
import com.siven.mapper.ProductMapper;
import com.siven.pojo.Product;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@Slf4j
public class ProductTool {

    @Resource
    private ProductMapper productMapper;

    @Tool(description = "创建/新增商品信息记录")
    public String createNewProduct(CreateProductRequest createProductRequest) {

        log.info("========== 调用MCP工具：创建/新增商品信息记录 ==========");
        log.info(String.format("| 参数 createProductRequest 为： %s", createProductRequest.toString()));
        log.info("========== End ==========");

        Product product = new Product();
        BeanUtils.copyProperties(createProductRequest, product);

        // 生成12为的随机数字
        product.setProductId(RandomStringUtils.randomNumeric(12));

        product.setCreateTime(LocalDateTime.now());
        product.setUpdateTime(LocalDateTime.now());

        productMapper.insert(product);

        return "商品信息创建成功";
    }

    @Transactional
    @Tool(description = "根据商品id删除商品记录")
    public String deleteProduct(String productName) {

        log.info("========== 调用MCP工具：deleteProduct() ==========");
        log.info(String.format("| 参数 productId 为： %s", productName));
        log.info("========== End ==========");

        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("product_id", productName);

        productMapper.delete(queryWrapper);

        return "商品信息删除成功";
    }

}
